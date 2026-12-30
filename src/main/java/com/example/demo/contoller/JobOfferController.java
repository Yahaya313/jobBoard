package com.example.demo.contoller;

import com.example.demo.entity.JobOfferEntity;
import com.example.demo.services.JobOfferService;
import com.example.demo.services.CompanyService;
import com.example.demo.services.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class JobOfferController {

    private final JobOfferService jobOfferService;
    private final CompanyService companyService;
    private final UsersService userService;

// =========================
// PAGES THYMELEAF
// =========================

    // Page d'accueil
    @GetMapping("/")
    public String home() {
        return "home";
    }

    // Liste des offres
    @GetMapping("/offers")
    public String offers(Model model) {
        model.addAttribute("offers", jobOfferService.findAll());
        return "offers";
    }

    // Détails d'une offre
    @GetMapping("/offers/{id}")
    public String offerDetails(@PathVariable Long id, Model model) {

        Optional<JobOfferEntity> offer = jobOfferService.findById(id);

        if (offer.isEmpty()) {
            return "redirect:/offers";
        }

        model.addAttribute("offer", offer.get());

        return "offer-details";
    }

    // Formulaire d'ajout d'une offre
    @GetMapping("/offers/new")
    public String newOffer(Model model) {

        model.addAttribute("offer", new JobOfferEntity());

        // Récupérer toutes les entreprises
        model.addAttribute("companies", companyService.findAll());

        // Récupérer tous les utilisateurs
        model.addAttribute("users", userService.findAll());

        return "offer-form";
    }

    @PostMapping("/offers/save")
    public String saveOffer(@ModelAttribute JobOfferEntity offer) {

        if (offer.getRecruiter() != null
                && offer.getRecruiter().getId() == null) {
            offer.setRecruiter(null);
        }

        jobOfferService.save(offer);

        return "redirect:/offers";
    }

    // Supprimer une offre
    @PostMapping("/offers/delete/{id}")
    public String deleteOffer(@PathVariable Long id) {

        jobOfferService.delete(id);

        return "redirect:/offers";
    }

// =========================
// API REST
// =========================

    // Ajouter une offre via API
    @PostMapping("/api/job-offers")
    @ResponseBody
    public JobOfferEntity save(@RequestBody JobOfferEntity jobOffer) {
        return jobOfferService.save(jobOffer);
    }

    // Récupérer toutes les offres via API
    @GetMapping("/api/job-offers")
    @ResponseBody
    public List<JobOfferEntity> findAll() {
        return jobOfferService.findAll();
    }

    // Récupérer une offre par ID via API
    @GetMapping("/api/job-offers/{id}")
    @ResponseBody
    public Optional<JobOfferEntity> findById(@PathVariable Long id) {
        return jobOfferService.findById(id);
    }

    // Supprimer une offre via API
    @DeleteMapping("/api/job-offers/{id}")
    @ResponseBody
    public void delete(@PathVariable Long id) {
        jobOfferService.delete(id);
    }

}