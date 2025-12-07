package com.queue.digitalqueue.service;

import com.queue.digitalqueue.model.Token;
import com.queue.digitalqueue.repository.TokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TokenService {

    @Autowired
    private TokenRepository tokenRepository;

    // Create a new token
    public Token createToken(int tokenNumber, String status) {
        Token token = new Token(tokenNumber, status);
        return tokenRepository.save(token);
    }

    // Get all tokens
    public List<Token> getAllTokens() {
        return tokenRepository.findAll();
    }

    // Update token status
    public Token updateTokenStatus(Long id, String status) {
        Token token = tokenRepository.findById(id).orElse(null);
        if (token != null) {
            token.setStatus(status);
            tokenRepository.save(token);
        }
        return token;
    }

    // Delete token
    public void deleteToken(Long id) {
        tokenRepository.deleteById(id);
    }
}
