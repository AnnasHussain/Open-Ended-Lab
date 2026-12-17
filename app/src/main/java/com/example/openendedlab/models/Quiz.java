package com.example.openendedlab.models;

public class Quiz {
    private int quizId;
    private int teacherId;
    private String title;
    private String subject;
    private String description;
    private int duration;
    private int totalMarks;
    private String createdAt;

    public Quiz() {}

    public Quiz(int quizId, int teacherId, String title, String subject, String description, int duration, int totalMarks, String createdAt) {
        this.quizId = quizId;
        this.teacherId = teacherId;
        this.title = title;
        this.subject = subject;
        this.description = description;
        this.duration = duration;
        this.totalMarks = totalMarks;
        this.createdAt = createdAt;
    }

    public int getQuizId() { return quizId; }
    public void setQuizId(int quizId) { this.quizId = quizId; }

    public int getTeacherId() { return teacherId; }
    public void setTeacherId(int teacherId) { this.teacherId = teacherId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public int getTotalMarks() { return totalMarks; }
    public void setTotalMarks(int totalMarks) { this.totalMarks = totalMarks; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
