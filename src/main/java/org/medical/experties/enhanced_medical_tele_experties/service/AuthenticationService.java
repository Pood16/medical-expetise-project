package org.medical.experties.enhanced_medical_tele_experties.service;

import org.medical.experties.enhanced_medical_tele_experties.entity.User;

import java.util.Optional;

public interface AuthenticationService {
    
    Optional<User> authenticate(String email, String password);
    
    boolean isValidCredentials(String email, String password);
    
    String hashPassword(String password);
    
    boolean verifyPassword(String password, String hashedPassword);
}