package com.evaluacion.vitairos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "checkins")
public class CheckIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String mood;

    @Column(length = 1000)
    private String note;

    @Column(nullable = false)
    private Long timestamp;

    public CheckIn() {
    }

    public CheckIn(String mood, String note, Long timestamp) {
        this.mood = mood;
        this.note = note;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public Long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }
}