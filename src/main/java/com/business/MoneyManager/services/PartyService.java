package com.business.MoneyManager.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.business.MoneyManager.models.Party;
import com.business.MoneyManager.models.User;
import com.business.MoneyManager.models.enums.PartyType;
import com.business.MoneyManager.repository.PartyRepository;
import com.business.MoneyManager.repository.UserRepository;

@Service
public class PartyService {

    private final PartyRepository partyRepository;
    private final UserRepository userRepository;

    public PartyService(PartyRepository partyRepository, UserRepository userRepository) {
        this.partyRepository = partyRepository;
        this.userRepository = userRepository;
    }

    public Party addParty(String email, String partyName, PartyType type) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        partyName = partyName.trim().toLowerCase();
        if (partyRepository.findByUserAndName(user, partyName).isPresent()) {
            throw new RuntimeException("Party with this name already exists!");
        }
        Party newParty = new Party();
        newParty.setName(partyName);
        newParty.setType(type);
        newParty.setUser(user);
        return partyRepository.save(newParty);
    }

    public List<Party> getAllPartiesForUser(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        return partyRepository.findByUser(user);
    }

    public Party updateParty(Long partyId, String partyName, PartyType partyType) {
        Party party = partyRepository.findById(partyId).orElseThrow(() -> new RuntimeException("Party not found!"));
        partyName = partyName.trim().toLowerCase();
        if(partyRepository.findByName(partyName) != null) {
            throw new RuntimeException("Party with this name already exists!");
        }
        party.setName(partyName);
        party.setType(partyType);
        return partyRepository.save(party);
    }

    public void deleteParty(Long partyId) {
        Party party = partyRepository.findById(partyId).orElseThrow(() -> new RuntimeException("Party not found!"));
        partyRepository.delete(party);
    }
}
