package com.techietact.util;

public class ResumeAnalyzerUtil {

    public static double basicResumeScore(String text) {
        int length = text.length();
        return Math.min(100, length / 50.0);
    }

    public static double atsScore(String text) {
        int keywords = 0;
        String[] skills = {"java", "spring", "sql", "angular", "html", "css"};
        String lower = text.toLowerCase();

        for (String skill : skills) {
            if (lower.contains(skill)) {
                keywords++;
            }
        }
        return (keywords * 100.0) / skills.length;
    }

    public static double jdMatchScore(String resume, String jd) {
        String r = resume.toLowerCase();
        String j = jd.toLowerCase();

        String[] jdWords = j.split("\\W+");
        int match = 0;

        for (String word : jdWords) {
            if (word.length() > 3 && r.contains(word)) {
                match++;
            }
        }
        return Math.min(100, (match * 100.0) / jdWords.length);
    }
}
