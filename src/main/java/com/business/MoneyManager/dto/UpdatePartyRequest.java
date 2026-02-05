package com.business.MoneyManager.dto;

import com.business.MoneyManager.models.enums.PartyType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdatePartyRequest {
    @NotBlank(message = "Party name required")
    private String partyName;
    @NotNull
    private PartyType partyType;
}
