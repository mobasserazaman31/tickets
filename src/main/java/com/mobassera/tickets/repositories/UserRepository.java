package com.mobassera.tickets.repositories;

import com.mobassera.tickets.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, java.util.UUID> {

    
    
}
