package com.queue.digitalqueue.controller;

import com.queue.digitalqueue.model.Token;
import com.queue.digitalqueue.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // Allow frontend to call API from any origin
@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    @Autowired
    private TokenService tokenService;

    // Create a new token
    @PostMapping
    public Token createToken(@RequestParam int tokenNumber) {
        return tokenService.createToken(tokenNumber, "pending");
    }

    // Get all tokens
    @GetMapping
    public List<Token> getAllTokens() {
        return tokenService.getAllTokens();
    }

    // Update token status
    @PutMapping("/{id}")
    public Token updateTokenStatus(@PathVariable Long id, @RequestParam String status) {
        return tokenService.updateTokenStatus(id, status);
    }

    // Delete token
    @DeleteMapping("/{id}")
    public String deleteToken(@PathVariable Long id) {
        tokenService.deleteToken(id);
        return "Token deleted successfully!";
    }
}
