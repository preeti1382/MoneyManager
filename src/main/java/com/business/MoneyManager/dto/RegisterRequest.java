package com.business.MoneyManager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Name required")
    private String name; 
    @NotBlank(message = "Email required")
    private String email; 
    @NotBlank(message = "Password required")
    private String password;
    @NotBlank(message = "BusinessName required")
    private  String businessName;
}
