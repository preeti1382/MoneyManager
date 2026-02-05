package com.business.MoneyManager.dto;

import com.business.MoneyManager.models.enums.PartyType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePartyRequest {
    @NotBlank(message = "Email required")
    private String email;
    @NotBlank(message = "Name is required")
    private String partyName;
    @NotNull
    private PartyType type;
}
