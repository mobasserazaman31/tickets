package com.mobassera.tickets.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mobassera.tickets.domain.entities.User;

public interface UserRepository extends JpaRepository<User, java.util.UUID> {

    
    
}
