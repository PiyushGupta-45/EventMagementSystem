package com.ncu.event.authservice.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.ncu.event.authservice.dto.SignupDto;

@Repository
public class AuthRepository {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AuthRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public boolean signUp(SignupDto cred, StringBuffer error) {
        try {
            String query = "INSERT INTO users (u_name, u_email, u_password) VALUES (?, ?, ?)";
            int rowsAffected = jdbcTemplate.update(query, cred.get_Name(), cred.get_Email(), cred.get_Password());
            return rowsAffected > 0;
        } catch (Exception ex) {
            error.append(ex.getMessage());
            System.out.println("Error during user signup: " + error);
            return false;
        }
    }

    public String getPasswordFromEmail(String email, StringBuffer error) {
        try {
            String query = "SELECT u_password FROM users WHERE u_email = ?";
            return jdbcTemplate.queryForObject(query, String.class, email);
        } catch (EmptyResultDataAccessException ex) {
            error.append("User not found with email: ").append(email);
            return null;
        } catch (Exception ex) {
            error.append(ex.getMessage());
            System.out.println("Error during user authentication: " + error);
            return null;
        }
    }
}