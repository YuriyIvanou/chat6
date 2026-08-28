package com.example.chat6.entity;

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

    @Column(name = "password_hash")
    private String passwordHash;

    @Column(name = "email", unique = true, nullable = false, length = 100)
    private String email;

    //Разделяемый первичный ключ (Shared Primary Key).
    //у связанной сущности AuthCredentials нет своего собственного независимого ID
    // Вместо этого её первичный ключ (ID) физически является внешним ключом (Foreign Key),
    // который в точности равен ID пользователя (User).

    //  Без @JoinColumn: Hibernate сгенерирует имя внешнего ключа автоматически (например, FKrm97vhywshv869aw89gq).
    //  Если для вас важна чистота миграций базы данных (например, в Liquibase или Flyway), то явное имя предпочтительнее.
    // Hibernate вместо credential_id генерирует user_user_id
    @JoinColumn(name = "credential_id", foreignKey = @ForeignKey(name = "auth_credentials_user_fk"))
    @MapsId
    @OneToOne
    private User user;
}
