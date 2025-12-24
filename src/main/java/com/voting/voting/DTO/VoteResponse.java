package com.voting.voting.DTO;

// Response after voting


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class VoteResponse {
    private Long id;
    private Long userId;
    private Long pollOptionId;

    public String getPollQuestion() {
        return pollQuestion;
    }

    public void setPollQuestion(String pollQuestion) {
        this.pollQuestion = pollQuestion;
    }

    public String getPollOptionText() {
        return pollOptionText;
    }

    public void setPollOptionText(String pollOptionText) {
        this.pollOptionText = pollOptionText;
    }

    public Long getPollOptionId() {
        return pollOptionId;
    }

    public void setPollOptionId(Long pollOptionId) {
        this.pollOptionId = pollOptionId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String pollOptionText;
    private String pollQuestion;
}
