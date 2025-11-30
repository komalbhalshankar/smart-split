package com.smartsplit.service;

import com.smartsplit.dto.RegisterRequest;
import com.smartsplit.entity.User;
import com.smartsplit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User register(RegisterRequest req) {
        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setPassword(req.getPassword()); // Simplified
        return repo.save(u);
    }

    public User getByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }
}
