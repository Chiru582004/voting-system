package com.voting.voting.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// This is NOT an @Entity. It's a simple class to structure the JSON data.
// This is NOT an @Entity. It's a simple class to structure the JSON data.
public class PollOptionData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;
    // Changed from 'text'

    // Constructors, Getters, and Setters
    public PollOptionData() {}

    public PollOptionData(Long id, String question) {
        this.id = id;
        this.question = question; // Changed from 'text'
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQuestion() { return question; } // Changed from 'getText'
    public void setQuestion(String question) { this.question = question; } // Changed from 'setText'
}