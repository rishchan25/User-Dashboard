package com.example.userdashboard.repository;

import com.example.userdashboard.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void save_shouldPersistUser() {
        User user = new User("Test User", "test@example.com", "User", "Active");

        User saved = userRepository.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("Test User");
        assertThat(saved.getEmail()).isEqualTo("test@example.com");
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void findAllByOrderByCreatedAtDesc_shouldReturnUsersSortedByCreatedAt() {
        userRepository.save(new User("First", "first@example.com", "User", "Active"));
        userRepository.save(new User("Second", "second@example.com", "User", "Active"));
        userRepository.save(new User("Third", "third@example.com", "User", "Active"));

        List<User> result = userRepository
                .findAllByOrderByCreatedAtDesc(PageRequest.of(0, 10, Sort.unsorted()))
                .getContent();

        assertThat(result).hasSize(3);
        // Most recently created first (Third was saved last)
        assertThat(result.get(0).getName()).isEqualTo("Third");
        assertThat(result.get(1).getName()).isEqualTo("Second");
        assertThat(result.get(2).getName()).isEqualTo("First");
    }

    @Test
    void findById_whenUserExists_shouldReturnUser() {
        User user = userRepository.save(new User("Find Me", "find@example.com", "User", "Active"));

        assertThat(userRepository.findById(user.getId())).isPresent();
        assertThat(userRepository.findById(user.getId()).get().getName()).isEqualTo("Find Me");
    }

    @Test
    void findById_whenUserNotExists_shouldReturnEmpty() {
        assertThat(userRepository.findById(999L)).isEmpty();
    }

    @Test
    void deleteById_shouldRemoveUser() {
        User user = userRepository.save(new User("Delete Me", "delete@example.com", "User", "Active"));

        userRepository.deleteById(user.getId());

        assertThat(userRepository.findById(user.getId())).isEmpty();
    }

    @Test
    void count_shouldReturnTotalUsers() {
        userRepository.save(new User("One", "one@example.com", "User", "Active"));
        userRepository.save(new User("Two", "two@example.com", "User", "Active"));

        assertThat(userRepository.count()).isEqualTo(2);
    }
}
