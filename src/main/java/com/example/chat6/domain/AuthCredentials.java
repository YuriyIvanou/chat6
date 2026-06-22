package com.example.chat6.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;



@Setter
@Getter
@Entity
@Table(name = "auth_credentials")
public class AuthCredentials {

    @Id
    @Column(name = "credential_id", nullable = false, columnDefinition = "uuid")
    private UUID credentialId;

    @Column(name = "login", nullable = false, unique = true, length = 50)
    private String login;

    @Column(name = "password_hash", nullable = false)
    private String  passwordHash;

    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String  email;

    @OneToOne
    @MapsId
    @JoinColumn(name = "credential_id", foreignKey = @ForeignKey(name = "auth_credentials_user_fk"))
    private User user;
}
