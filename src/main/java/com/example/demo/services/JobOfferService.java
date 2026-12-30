package com.example.demo.services;

import com.example.demo.entity.JobOfferEntity;
import com.example.demo.repository.JobOfferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JobOfferService {

    private final JobOfferRepository jobOfferRepository;

    public JobOfferEntity save(JobOfferEntity jobOffer) {
        return jobOfferRepository.save(jobOffer);
    }

    public List<JobOfferEntity> findAll() {
        return jobOfferRepository.findAll();
    }

    public Optional<JobOfferEntity> findById(Long id) {
        return jobOfferRepository.findById(id);
    }

    public void delete(Long id) {
        jobOfferRepository.deleteById(id);
    }
}
