package com.leafora.service;

import com.leafora.model.User;
import com.leafora.repository.UserRepository;
import com.leafora.util.PasswordUtil;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public boolean emailExists(String email) {
        return userRepo.existsByEmail(email);
    }

    public boolean mobileExists(String mobile) {
        return userRepo.existsByMobile(mobile);
    }

    public User registerUser(User user) {
        user.setPassword(PasswordUtil.hashPassword(user.getPassword()));
        return userRepo.save(user);
    }

    public User login(String identifier, String rawPassword) {
        Optional<User> userOpt = userRepo.findByEmail(identifier);
        if (userOpt.isEmpty()) {
            userOpt = userRepo.findByMobile(identifier);
        }
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (PasswordUtil.verifyPassword(rawPassword, user.getPassword())) {
                return user;
            }
        }
        return null;
    }

    public Optional<User> findByIdentifier(String identifier) {
        Optional<User> u = userRepo.findByEmail(identifier);
        if (u.isEmpty()) u = userRepo.findByMobile(identifier);
        return u;
    }

    public boolean verifyCurrentPassword(String identifier, String rawPassword) {
        Optional<User> u = findByIdentifier(identifier);
        return u.filter(user -> PasswordUtil.verifyPassword(rawPassword, user.getPassword())).isPresent();
    }

    public boolean updatePassword(String identifier, String newPassword) {
        Optional<User> u = findByIdentifier(identifier);
        if (u.isPresent()) {
            User user = u.get();
            user.setPassword(PasswordUtil.hashPassword(newPassword));
            userRepo.save(user);
            return true;
        }
        return false;
    }
}
