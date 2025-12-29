package com.techietact.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResumeAnalysisResponse {

    private String fileName;
    private double resumeScore;
    private double atsScore;
    private double jdMatchScore;
    private boolean shortlisted;
    private String matchedSkills;
    private String missingSkills;
    private String recommendation;
    private int rank;
}
