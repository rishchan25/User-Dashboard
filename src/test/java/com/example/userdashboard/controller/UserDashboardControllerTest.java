package com.example.userdashboard.controller;

import com.example.userdashboard.entity.User;
import com.example.userdashboard.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserDashboardController.class)
class UserDashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @Test
    void getUsers_shouldReturnUsersWithPagination() throws Exception {
        User user = createUser(1L, "Alice", "alice@example.com", "Admin", "Active");
        when(userService.getUsers(10, 0)).thenReturn(List.of(user));
        when(userService.getTotalCount()).thenReturn(1L);

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.users").isArray())
                .andExpect(jsonPath("$.users.length()").value(1))
                .andExpect(jsonPath("$.users[0].name").value("Alice"))
                .andExpect(jsonPath("$.users[0].email").value("alice@example.com"))
                .andExpect(jsonPath("$.total").value(1))
                .andExpect(jsonPath("$.limit").value(10))
                .andExpect(jsonPath("$.skip").value(0));

        verify(userService).getUsers(10, 0);
        verify(userService).getTotalCount();
    }

    @Test
    void getUsers_withLimitAndSkip_shouldPassParamsToService() throws Exception {
        when(userService.getUsers(5, 10)).thenReturn(Collections.emptyList());
        when(userService.getTotalCount()).thenReturn(20L);

        mockMvc.perform(get("/api/users")
                        .param("limit", "5")
                        .param("skip", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.limit").value(5))
                .andExpect(jsonPath("$.skip").value(10));

        verify(userService).getUsers(5, 10);
    }

    @Test
    void getUsers_withInvalidLimit_shouldClampToValidRange() throws Exception {
        when(userService.getUsers(100, 0)).thenReturn(Collections.emptyList());
        when(userService.getTotalCount()).thenReturn(0L);

        mockMvc.perform(get("/api/users").param("limit", "500"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.limit").value(100));

        verify(userService).getUsers(100, 0);
    }

    @Test
    void getUsers_withNegativeSkip_shouldClampToZero() throws Exception {
        when(userService.getUsers(10, 0)).thenReturn(Collections.emptyList());
        when(userService.getTotalCount()).thenReturn(0L);

        mockMvc.perform(get("/api/users").param("skip", "-5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.skip").value(0));

        verify(userService).getUsers(10, 0);
    }

    @Test
    void createUser_shouldReturn201WithCreatedUser() throws Exception {
        User requestUser = new User("John Doe", "john@example.com", "User", "Active");
        User createdUser = createUser(1L, "John Doe", "john@example.com", "User", "Active");

        when(userService.createUser(any(User.class))).thenReturn(createdUser);

        mockMvc.perform(post("/api/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestUser)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john@example.com"));

        verify(userService).createUser(any(User.class));
    }

    @Test
    void updateUser_whenUserExists_shouldReturn200WithUpdatedUser() throws Exception {
        User updateRequest = new User("Alice Updated", "alice.updated@example.com", "Admin", "Inactive");
        User updatedUser = createUser(1L, "Alice Updated", "alice.updated@example.com", "Admin", "Inactive");

        when(userService.updateUser(1L, updateRequest)).thenReturn(Optional.of(updatedUser));

        mockMvc.perform(put("/api/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice Updated"))
                .andExpect(jsonPath("$.status").value("Inactive"));

        verify(userService).updateUser(1L, updateRequest);
    }

    @Test
    void updateUser_whenUserNotFound_shouldReturn404() throws Exception {
        User updateRequest = new User("Alice Updated", "alice@example.com", "Admin", "Active");
        when(userService.updateUser(999L, updateRequest)).thenReturn(Optional.empty());

        mockMvc.perform(put("/api/users/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isNotFound());

        verify(userService).updateUser(999L, updateRequest);
    }

    @Test
    void deleteUser_whenUserExists_shouldReturn204() throws Exception {
        when(userService.deleteUser(1L)).thenReturn(true);

        mockMvc.perform(delete("/api/users/1"))
                .andExpect(status().isNoContent());

        verify(userService).deleteUser(1L);
    }

    @Test
    void deleteUser_whenUserNotFound_shouldReturn404() throws Exception {
        when(userService.deleteUser(999L)).thenReturn(false);

        mockMvc.perform(delete("/api/users/999"))
                .andExpect(status().isNotFound());

        verify(userService).deleteUser(999L);
    }

    private User createUser(Long id, String name, String email, String role, String status) {
        User user = new User(name, email, role, status);
        user.setId(id);
        user.setCreatedAt(LocalDateTime.now());
        return user;
    }
}
