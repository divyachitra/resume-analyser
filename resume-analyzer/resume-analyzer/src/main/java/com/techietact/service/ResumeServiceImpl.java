package com.techietact.service;

import java.util.ArrayList;
import java.util.List;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.techietact.DTO.ResumeAnalysisResponse;
import com.techietact.entity.ResumeEntity;
import com.techietact.repository.ResumeRepository;
import com.techietact.util.ResumeAnalyzerUtil;

@Service
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository repository;
    private final Tika tika = new Tika();

    public ResumeServiceImpl(ResumeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ResumeAnalysisResponse> analyzeResumes(
            List<MultipartFile> files,
            String jobDescription) {

        List<ResumeAnalysisResponse> responses = new ArrayList<>();

        for (MultipartFile file : files) {
            try {
                // 1️⃣ Extract text
                String resumeText = tika.parseToString(file.getInputStream());

                // 2️⃣ Scores
                double resumeScore = ResumeAnalyzerUtil.basicResumeScore(resumeText);
                double atsScore = ResumeAnalyzerUtil.atsScore(resumeText);
                double jdScore = ResumeAnalyzerUtil.jdMatchScore(resumeText, jobDescription);

                boolean shortlisted = jdScore >= 60;

                // 3️⃣ Save entity
                ResumeEntity entity = new ResumeEntity(
                        null,
                        file.getOriginalFilename(),
                        resumeText,
                        resumeScore,
                        atsScore
                );
                repository.save(entity);

                // 4️⃣ Prepare DTO USING SETTERS
                ResumeAnalysisResponse response = new ResumeAnalysisResponse();
                response.setFileName(file.getOriginalFilename());
                response.setResumeScore(resumeScore);
                response.setAtsScore(atsScore);
                response.setJdMatchScore(jdScore);
                response.setShortlisted(shortlisted);

                // Optional AI info
                response.setMatchedSkills("java, spring, sql, angular");
                response.setMissingSkills("");
                response.setRecommendation(
                        shortlisted
                                ? "Shortlisted – Good JD Match"
                                : "Not Shortlisted – Improve JD Match"
                );

                responses.add(response);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        // 5️⃣ Sort by JD score
        responses.sort((a, b) ->
                Double.compare(b.getJdMatchScore(), a.getJdMatchScore()));

        // 6️⃣ Assign rank
        int rank = 1;
        for (ResumeAnalysisResponse r : responses) {
            r.setRank(rank++);
        }

        return responses;
    }
}
		