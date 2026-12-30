package com.example.demo.services;

import com.example.demo.entity.CompanyEntity;
import com.example.demo.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyEntity save(CompanyEntity company) {
        return companyRepository.save(company);
    }

    public List<CompanyEntity> findAll() {
        return companyRepository.findAll();
    }

    public Optional<CompanyEntity> findById(Long id) {
        return companyRepository.findById(id);
    }

    public void delete(Long id) {
        companyRepository.deleteById(id);
    }
}
