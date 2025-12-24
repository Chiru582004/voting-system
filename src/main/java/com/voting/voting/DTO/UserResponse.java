package com.voting.voting.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

// For sending user details in responses
@Data
@Getter
@Setter
public class UserResponse {
    private Long id;
    private String name;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String email;
}
