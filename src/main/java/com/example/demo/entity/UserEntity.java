package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstname;

    @Column(nullable = false, length = 100)
    private String lastname;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 20)
    private String role;

    // Un candidat peut effectuer plusieurs candidatures
    @OneToMany(mappedBy = "user")
    private List<CandidatureEntity> applications;

    // Un recruteur peut publier plusieurs offres
    @OneToMany(mappedBy = "recruiter")
    private List<JobOfferEntity> jobOffers;

}
