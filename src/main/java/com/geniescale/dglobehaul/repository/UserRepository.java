package com.geniescale.dglobehaul.repository;

import com.geniescale.dglobehaul.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> , JpaSpecificationExecutor<User> {

    Optional<User> findByUsernameIgnoreCase(String username);
}
