package com.business.MoneyManager.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.business.MoneyManager.models.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email); // for login

    boolean existsByEmail(String email); // for checking duplicates

    List<User> getByName(String name);
}
