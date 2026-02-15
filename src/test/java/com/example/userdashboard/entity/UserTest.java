package com.example.userdashboard.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class UserTest {

    @Test
    void defaultConstructor_shouldCreateEmptyUser() {
        User user = new User();

        assertThat(user.getId()).isNull();
        assertThat(user.getName()).isNull();
        assertThat(user.getEmail()).isNull();
        assertThat(user.getRole()).isNull();
        assertThat(user.getStatus()).isNull();
        assertThat(user.getCreatedAt()).isNull();
    }

    @Test
    void constructor_withAllFields_shouldSetValues() {
        User user = new User("Alice Johnson", "alice@example.com", "Admin", "Active");

        assertThat(user.getName()).isEqualTo("Alice Johnson");
        assertThat(user.getEmail()).isEqualTo("alice@example.com");
        assertThat(user.getRole()).isEqualTo("Admin");
        assertThat(user.getStatus()).isEqualTo("Active");
    }

    @Test
    void setters_shouldUpdateValues() {
        User user = new User();

        user.setId(1L);
        user.setName("Bob Smith");
        user.setEmail("bob@example.com");
        user.setRole("User");
        user.setStatus("Inactive");
        LocalDateTime now = LocalDateTime.now();
        user.setCreatedAt(now);

        assertThat(user.getId()).isEqualTo(1L);
        assertThat(user.getName()).isEqualTo("Bob Smith");
        assertThat(user.getEmail()).isEqualTo("bob@example.com");
        assertThat(user.getRole()).isEqualTo("User");
        assertThat(user.getStatus()).isEqualTo("Inactive");
        assertThat(user.getCreatedAt()).isEqualTo(now);
    }

    @Test
    void getters_shouldReturnSetValues() {
        User user = new User("Carol", "carol@example.com", "Moderator", "Active");
        user.setId(3L);
        LocalDateTime createdAt = LocalDateTime.of(2024, 2, 10, 12, 0);
        user.setCreatedAt(createdAt);

        assertThat(user.getId()).isEqualTo(3L);
        assertThat(user.getName()).isEqualTo("Carol");
        assertThat(user.getEmail()).isEqualTo("carol@example.com");
        assertThat(user.getRole()).isEqualTo("Moderator");
        assertThat(user.getStatus()).isEqualTo("Active");
        assertThat(user.getCreatedAt()).isEqualTo(createdAt);
    }
}
