package com.klef.fsad.skill07.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    private Long courseId;
    private String title;
    private String duration;
    private double fee;

    // Getters
    public Long getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getDuration() {
        return duration;
    }

    public double getFee() {
        return fee;
    }

    // Setters
    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }
}