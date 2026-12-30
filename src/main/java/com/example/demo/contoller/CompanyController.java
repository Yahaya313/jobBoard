package com.example.demo.contoller;

import com.example.demo.entity.CompanyEntity;
import com.example.demo.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    // ==========================
    // PAGES THYMELEAF
    // ==========================

    // Afficher toutes les entreprises
    @GetMapping("/companies")
    public String findAllCompanies(Model model) {
        model.addAttribute("companies", companyService.findAll());
        return "companies";
    }

    // Afficher le formulaire d'ajout
    @GetMapping("/companies/new")
    public String showForm(Model model) {
        model.addAttribute("company", new CompanyEntity());
        return "company-form";
    }

    // Enregistrer une entreprise
    @PostMapping("/companies/save")
    public String saveCompany(@ModelAttribute CompanyEntity company) {
        companyService.save(company);
        return "redirect:/companies";
    }

    // ==========================
    // API REST
    // ==========================

    // Ajouter une entreprise via API
    @PostMapping("/api/companies")
    @ResponseBody
    public CompanyEntity save(@RequestBody CompanyEntity company) {
        return companyService.save(company);
    }

    // Récupérer toutes les entreprises via API
    @GetMapping("/api/companies")
    @ResponseBody
    public List<CompanyEntity> findAll() {
        return companyService.findAll();
    }

    // Récupérer une entreprise par ID
    @GetMapping("/api/companies/{id}")
    @ResponseBody
    public Optional<CompanyEntity> findById(@PathVariable Long id) {
        return companyService.findById(id);
    }

    // Supprimer une entreprise via API
    @DeleteMapping("/api/companies/{id}")
    @ResponseBody
    public void delete(@PathVariable Long id) {
        companyService.delete(id);
    }
}