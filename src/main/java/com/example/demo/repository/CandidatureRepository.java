package com.example.demo.repository;

import com.example.demo.entity.CandidatureEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidatureRepository extends JpaRepository<CandidatureEntity,Long> {
}
