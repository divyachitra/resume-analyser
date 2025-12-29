package com.techietact.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "resumes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResumeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Original resume file name
    @Column(nullable = false)
    private String fileName;

    // Extracted resume text (PDF/DOC)
    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String extractedText;

    // Overall resume score
    private double resumeScore;

    // ATS compatibility score
    private double atsScore;
}
