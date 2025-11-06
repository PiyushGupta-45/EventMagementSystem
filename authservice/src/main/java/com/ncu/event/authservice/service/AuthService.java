// ...existing code...
package com.ncu.event.authservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ncu.event.authservice.dto.AuthDto;
import com.ncu.event.authservice.dto.ReturnDto;
import com.ncu.event.authservice.dto.SignupDto;
import com.ncu.event.authservice.repository.AuthRepository;

@Service
public class AuthService {

    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder;    

    @Autowired
    public AuthService(AuthRepository authRepository, PasswordEncoder passwordEncoder) {
        this.authRepository = authRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean signUp(SignupDto cred, ReturnDto response) {
        // Validate input
        if (cred == null || cred.get_Email() == null || cred.get_Password() == null || cred.get_Name() == null) {
            response.set_Status("Invalid input: email, password, and name are required");
            response.set_Email(cred != null ? cred.get_Email() : null);
            return false;
        }

        // Normalize input
        String email = cred.get_Email().trim().toLowerCase();
        String rawPassword = cred.get_Password().trim();
        cred.set_Email(email);
        cred.set_Password(passwordEncoder.encode(rawPassword));
        
        StringBuffer error = new StringBuffer();
        boolean isSuccess = authRepository.signUp(cred, error);
        
        if (isSuccess) {
            response.set_Status("User registration successful.");
        } else {
            response.set_Status("User registration failed: " + error.toString());
        }
        response.set_Email(email);
        return isSuccess;
    }

    public boolean authenticate(AuthDto cred) {
        // Validate input
        if (cred == null || cred.get_Email() == null || cred.get_Password() == null) {
            return false;
        }

        String email = cred.get_Email().trim().toLowerCase();
        String password = cred.get_Password().trim();
        StringBuffer error = new StringBuffer();
        
        String hashedPasswordFromDB = authRepository.getPasswordFromEmail(email, error);
        
        if (hashedPasswordFromDB != null && passwordEncoder.matches(password, hashedPasswordFromDB)) {
            return true;
        }
        return false;
    }

    public String authenticateAndGenerateToken(AuthDto cred, com.ncu.event.authservice.config.JwtUtil jwtUtil) {
        // Validate input
        if (cred == null || cred.get_Email() == null || cred.get_Password() == null) {
            return null;
        }

        String email = cred.get_Email().trim().toLowerCase();
        String password = cred.get_Password().trim();
        StringBuffer error = new StringBuffer();

        String hashedPasswordFromDB = authRepository.getPasswordFromEmail(email, error);

        if (hashedPasswordFromDB != null && passwordEncoder.matches(password, hashedPasswordFromDB)) {
            // Return JWT
            return jwtUtil.generateToken(email);
        }
        return null;
    }
}
