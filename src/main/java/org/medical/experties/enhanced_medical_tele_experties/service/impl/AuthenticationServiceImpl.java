package org.medical.experties.enhanced_medical_tele_experties.service.impl;

import org.medical.experties.enhanced_medical_tele_experties.dao.DaoFactory;
import org.medical.experties.enhanced_medical_tele_experties.dao.UserDao;
import org.medical.experties.enhanced_medical_tele_experties.entity.User;
import org.medical.experties.enhanced_medical_tele_experties.service.AuthenticationService;
import org.mindrot.jbcrypt.BCrypt;

import java.util.Optional;

public class AuthenticationServiceImpl implements AuthenticationService {
    
    private final UserDao userDao;
    
    public AuthenticationServiceImpl() {
        this.userDao = DaoFactory.getInstance().getUserDao();
    }
    
    @Override
    public Optional<User> authenticate(String email, String password) {
        Optional<User> userOpt = userDao.findByEmail(email);
        if (userOpt.isPresent() && verifyPassword(password, userOpt.get().getPassword())) {
            return userOpt;
        }
        return Optional.empty();
    }
    
    @Override
    public boolean isValidCredentials(String email, String password) {
        return authenticate(email, password).isPresent();
    }
    
    @Override
    public String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
    
    @Override
    public boolean verifyPassword(String password, String hashedPassword) {
        return BCrypt.checkpw(password, hashedPassword);
    }
}