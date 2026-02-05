package com.business.MoneyManager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.business.MoneyManager.dto.CreatePartyRequest;
import com.business.MoneyManager.dto.UpdatePartyRequest;
import com.business.MoneyManager.models.Party;
import com.business.MoneyManager.services.PartyService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/party")
public class PartyController {
    private final PartyService partyService;

    public PartyController(PartyService partyService) {
        this.partyService = partyService;
    }

    @PostMapping
    public ResponseEntity<String> addParty(@Valid @RequestBody CreatePartyRequest requestBody) {
        partyService.addParty(requestBody.getEmail(), requestBody.getPartyName(), requestBody.getType());
        return ResponseEntity.status(HttpStatus.CREATED).body("Party added successfully!");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteParty(@PathVariable("id")  Long partyId) {
        partyService.deleteParty(partyId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateParty(@Valid @PathVariable("id") Long partyId, @RequestBody UpdatePartyRequest requestBody) {
        partyService.updateParty(partyId, requestBody.getPartyName(), requestBody.getPartyType());
        return ResponseEntity.status(HttpStatus.OK).body("Party updated successfully!");
    }

    @GetMapping
    public List<Party> getParty(Authentication authentication) {
        String email = authentication.getName();
        return partyService.getAllPartiesForUser(email);
    }

}
