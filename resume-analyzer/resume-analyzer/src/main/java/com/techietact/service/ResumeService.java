package com.techietact.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.techietact.DTO.ResumeAnalysisResponse;

public interface ResumeService {
	 List<ResumeAnalysisResponse> analyzeResumes(
	            List<MultipartFile> files,
	            String jobDescription
	    );

}
