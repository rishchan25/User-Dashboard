package com.example.userdashboard.config;

import com.example.userdashboard.entity.User;
import com.example.userdashboard.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.CommandLineRunner;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DataLoaderTest {

    @Mock
    private UserRepository userRepository;

    private final DataLoader dataLoader = new DataLoader();

    @Test
    @SuppressWarnings("unchecked")
    void initDatabase_whenDatabaseEmpty_shouldLoadDummyUsers() throws Exception {
        when(userRepository.count()).thenReturn(0L);
        when(userRepository.saveAll(anyIterable())).thenAnswer(invocation -> invocation.getArgument(0));

        CommandLineRunner runner = dataLoader.initDatabase(userRepository);
        runner.run();

        ArgumentCaptor<List<User>> captor = ArgumentCaptor.forClass(List.class);
        verify(userRepository).saveAll(captor.capture());

        List<User> savedUsers = captor.getValue();
        assertThat(savedUsers).hasSize(12);
        assertThat(savedUsers.get(0).getName()).isEqualTo("Alice Johnson");
        assertThat(savedUsers.get(0).getEmail()).isEqualTo("alice.johnson@example.com");
        assertThat(savedUsers.get(11).getName()).isEqualTo("Leo Jackson");
    }

    @Test
    void initDatabase_whenDatabaseNotEmpty_shouldNotLoadUsers() throws Exception {
        when(userRepository.count()).thenReturn(5L);

        CommandLineRunner runner = dataLoader.initDatabase(userRepository);
        runner.run();

        verify(userRepository).count();
        verify(userRepository, never()).saveAll(any());
    }
}
