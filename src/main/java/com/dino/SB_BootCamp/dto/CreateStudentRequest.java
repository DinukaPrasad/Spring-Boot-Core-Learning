package com.dino.SB_BootCamp.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 4, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;

    public CreateStudentRequest(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

}
