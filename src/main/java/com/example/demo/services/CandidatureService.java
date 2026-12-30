package com.example.demo.services;

import com.example.demo.entity.CandidatureEntity;
import com.example.demo.repository.CandidatureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CandidatureService {
    private final CandidatureRepository candidatureRepository;
    public CandidatureEntity save(CandidatureEntity candidature) {
        return candidatureRepository.save(candidature);
    }

    public List<CandidatureEntity> findAll() {
        return candidatureRepository.findAll();
    }

    public Optional<CandidatureEntity> findById(Long id) {
        return candidatureRepository.findById(id);
    }

    public void delete(Long id) {
        candidatureRepository.deleteById(id);
    }
}
