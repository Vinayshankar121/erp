package com.tm.login.repository;

import com.tm.login.entity.LoginEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoginRepository extends JpaRepository<LoginEntity, Long> {

    Optional<LoginEntity> findByEmail(String email);

    Optional<LoginEntity> findByUsername(String username);
}
