package com.techietact.Controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.techietact.DTO.ResumeAnalysisResponse;
import com.techietact.service.ResumeService;
@CrossOrigin("*")
@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping(
        value = "/analyze",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public List<ResumeAnalysisResponse> analyzeResumes(
            @RequestParam("jobDescription") String jobDescription,
            @RequestParam("files") List<MultipartFile> files) {

        System.out.println("Job Description received");
        System.out.println("Total resumes uploaded: " + files.size());

        return resumeService.analyzeResumes(files, jobDescription);
    }
}
