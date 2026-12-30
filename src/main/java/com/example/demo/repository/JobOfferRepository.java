package com.example.demo.repository;

import com.example.demo.entity.JobOfferEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobOfferRepository extends JpaRepository<JobOfferEntity,Long> {
}
