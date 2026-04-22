/**
 * 
 */
package com.mezt.gestion_transaction.contolers;

/**
 * Description de la classe UserController
 *@author meza
 *@since Apr 16, 2026
 */	
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mezt.gestion_transaction.models.User;
import com.mezt.gestion_transaction.services.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Gestion des Utilisateurs", description = "API pour gérer les clients de la banque")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @Operation(summary = "Ajouter un nouvel utilisateur", description = "Enregistre un utilisateur avec son nom et son solde initial")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    @GetMapping
    @Operation(summary = "Lister les utilisateurs", description = "Récupère la liste complète des clients de la banque")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}