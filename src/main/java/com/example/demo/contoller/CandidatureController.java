package com.example.demo.contoller;

import com.example.demo.entity.CandidatureEntity;
import com.example.demo.services.CandidatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class CandidatureController {
    private final CandidatureService candidatureService;

    // Ajouter une candidature
    @PostMapping
    public CandidatureEntity save(@RequestBody CandidatureEntity candidature) {
        return candidatureService.save(candidature);
    }

    // Récupérer toutes les candidatures
    @GetMapping
    public List<CandidatureEntity> findAll() {
        return candidatureService.findAll();
    }

    // Récupérer une candidature par ID
    @GetMapping("/{id}")
    public Optional<CandidatureEntity> findById(@PathVariable Long id) {
        return candidatureService.findById(id);
    }

    // Supprimer une candidature
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        candidatureService.delete(id);
    }
}
