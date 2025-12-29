package com.bank.user.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    private LocalDate dob;

    @Column(unique = true)
    private String email;

    private String phoneNumber;

    private String residentialAddress;

    private String preferredAccount;

    private String idType;

    private String idNumber;

    private String occupation;

    private LocalDate registrationDate;

    private String password;
}
