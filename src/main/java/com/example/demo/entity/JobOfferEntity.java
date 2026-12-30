package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
@Entity
@Table(name = "job_offers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobOfferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 30)
    private String type;

    @Column(length = 100)
    private String location;

    @Column(precision = 12, scale = 2)
    private BigDecimal salary;

    @Column(length = 20)
    @Builder.Default
    private String status = "PUBLISHED";

    // Plusieurs offres peuvent appartenir à une entreprise
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity company;

    // Plusieurs offres peuvent être publiées par un recruteur
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id")
    private UserEntity recruiter;

    // Une offre peut recevoir plusieurs candidatures
    @OneToMany(mappedBy = "jobOffer")
    private List<CandidatureEntity> candidatures;
}
