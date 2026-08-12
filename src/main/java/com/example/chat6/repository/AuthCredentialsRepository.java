package com.example.chat6.repository;

import com.example.chat6.entity.AuthCredentials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface AuthCredentialsRepository extends JpaRepository<AuthCredentials, Long> {

    boolean existsByLogin(String login);

    boolean existsByEmail(String email);
}
