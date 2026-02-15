package com.example.userdashboard.service;

import com.example.userdashboard.entity.User;
import com.example.userdashboard.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers(int limit, int skip) {
        int page = skip / limit;
        Pageable pageable = PageRequest.of(page, limit, Sort.by("createdAt").descending());
        return userRepository.findAllByOrderByCreatedAtDesc(pageable).getContent();
    }

    public long getTotalCount() {
        return userRepository.count();
    }

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> updateUser(Long id, User userDetails) {
        return userRepository.findById(id)
                .map(existing -> {
                    existing.setName(userDetails.getName());
                    existing.setEmail(userDetails.getEmail());
                    existing.setRole(userDetails.getRole());
                    existing.setStatus(userDetails.getStatus());
                    return userRepository.save(existing);
                });
    }

    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
