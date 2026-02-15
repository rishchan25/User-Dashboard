package com.example.userdashboard.config;

import com.example.userdashboard.entity.User;
import com.example.userdashboard.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataLoader {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    @Bean
    CommandLineRunner initDatabase(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                log.info("Loading dummy user data...");

                List<User> dummyUsers = List.of(
                    new User("Alice Johnson", "alice.johnson@example.com", "Admin", "Active"),
                    new User("Bob Smith", "bob.smith@example.com", "User", "Active"),
                    new User("Carol Williams", "carol.williams@example.com", "Moderator", "Active"),
                    new User("David Brown", "david.brown@example.com", "User", "Inactive"),
                    new User("Eve Davis", "eve.davis@example.com", "Admin", "Active"),
                    new User("Frank Miller", "frank.miller@example.com", "User", "Active"),
                    new User("Grace Wilson", "grace.wilson@example.com", "Moderator", "Active"),
                    new User("Henry Moore", "henry.moore@example.com", "User", "Inactive"),
                    new User("Ivy Taylor", "ivy.taylor@example.com", "User", "Active"),
                    new User("Jack Anderson", "jack.anderson@example.com", "Admin", "Active"),
                    new User("Kate Thomas", "kate.thomas@example.com", "User", "Active"),
                    new User("Leo Jackson", "leo.jackson@example.com", "Moderator", "Inactive")
                );

                userRepository.saveAll(dummyUsers);
                log.info("Loaded {} dummy users into database", dummyUsers.size());
            }
        };
    }
}
