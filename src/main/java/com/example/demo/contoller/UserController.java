package com.example.demo.contoller;

import com.example.demo.entity.UserEntity;
import com.example.demo.services.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UsersService userService;

    // Ajouter un utilisateur
    @PostMapping
    public UserEntity save(@RequestBody UserEntity user) {
        return userService.save(user);
    }

    // Récupérer tous les utilisateurs
    @GetMapping
    public List<UserEntity> findAll() {
        return userService.findAll();
    }

    // Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public Optional<UserEntity> findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    // Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
