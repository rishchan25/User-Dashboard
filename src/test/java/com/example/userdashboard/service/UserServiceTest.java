package com.example.userdashboard.service;

import com.example.userdashboard.entity.User;
import com.example.userdashboard.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("Alice Johnson", "alice@example.com", "Admin", "Active");
        user.setId(1L);
    }

    @Test
    void getUsers_shouldReturnPaginatedUsers() {
        List<User> users = List.of(user);
        Page<User> page = new PageImpl<>(users);
        when(userRepository.findAllByOrderByCreatedAtDesc(any(Pageable.class))).thenReturn(page);

        List<User> result = userService.getUsers(10, 0);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Alice Johnson");
        verify(userRepository).findAllByOrderByCreatedAtDesc(any(Pageable.class));
    }

    @Test
    void getUsers_withSkip_shouldCalculateCorrectPage() {
        when(userRepository.findAllByOrderByCreatedAtDesc(any(Pageable.class)))
                .thenReturn(new PageImpl<>(Collections.emptyList()));

        userService.getUsers(5, 10);

        verify(userRepository).findAllByOrderByCreatedAtDesc(
                argThat(pageable -> {
                    PageRequest pr = (PageRequest) pageable;
                    return pr.getPageNumber() == 2 && pr.getPageSize() == 5;
                }));
    }

    @Test
    void getTotalCount_shouldReturnRepositoryCount() {
        when(userRepository.count()).thenReturn(12L);

        long result = userService.getTotalCount();

        assertThat(result).isEqualTo(12L);
        verify(userRepository).count();
    }

    @Test
    void findById_whenUserExists_shouldReturnUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        Optional<User> result = userService.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getId()).isEqualTo(1L);
        assertThat(result.get().getName()).isEqualTo("Alice Johnson");
        verify(userRepository).findById(1L);
    }

    @Test
    void findById_whenUserNotExists_shouldReturnEmpty() {
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<User> result = userService.findById(999L);

        assertThat(result).isEmpty();
        verify(userRepository).findById(999L);
    }

    @Test
    void createUser_shouldSaveAndReturnUser() {
        User newUser = new User("John Doe", "john@example.com", "User", "Active");
        User savedUser = new User("John Doe", "john@example.com", "User", "Active");
        savedUser.setId(1L);
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.createUser(newUser);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("John Doe");
        verify(userRepository).save(newUser);
    }

    @Test
    void updateUser_whenUserExists_shouldUpdateAndReturnUser() {
        User updateDetails = new User("Alice Updated", "alice.updated@example.com", "Moderator", "Inactive");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Optional<User> result = userService.updateUser(1L, updateDetails);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Alice Updated");
        assertThat(result.get().getEmail()).isEqualTo("alice.updated@example.com");
        assertThat(result.get().getRole()).isEqualTo("Moderator");
        assertThat(result.get().getStatus()).isEqualTo("Inactive");
        verify(userRepository).findById(1L);
        verify(userRepository).save(user);
    }

    @Test
    void updateUser_whenUserNotExists_shouldReturnEmpty() {
        User updateDetails = new User("Alice Updated", "alice@example.com", "Admin", "Active");
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<User> result = userService.updateUser(999L, updateDetails);

        assertThat(result).isEmpty();
        verify(userRepository).findById(999L);
        verify(userRepository, never()).save(any());
    }

    @Test
    void deleteUser_whenUserExists_shouldReturnTrueAndDelete() {
        when(userRepository.existsById(1L)).thenReturn(true);
        doNothing().when(userRepository).deleteById(1L);

        boolean result = userService.deleteUser(1L);

        assertThat(result).isTrue();
        verify(userRepository).existsById(1L);
        verify(userRepository).deleteById(1L);
    }

    @Test
    void deleteUser_whenUserNotExists_shouldReturnFalse() {
        when(userRepository.existsById(999L)).thenReturn(false);

        boolean result = userService.deleteUser(999L);

        assertThat(result).isFalse();
        verify(userRepository).existsById(999L);
        verify(userRepository, never()).deleteById(any());
    }
}
