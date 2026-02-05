package com.business.MoneyManager.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.business.MoneyManager.models.Party;
import com.business.MoneyManager.models.User;

public interface PartyRepository extends JpaRepository<Party, Long> {
    List<Party> findByUser(User user); // list all parties for given business owner

    Optional<Party> findByUserAndName(User user, String name);

    Party findByName(String name);

    Optional<Party> findByIdAndEmail(Long id, String email);

    Optional<Party> findByNameAndEmail(String name, String email);
}
