package com.example.AuthX.config;

import com.example.AuthX.entity.Role;
import com.example.AuthX.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public DataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.findByName(Role.ERole.ROLE_USER).isEmpty()) {
            roleRepository.save(Role.builder().name(Role.ERole.ROLE_USER).build());
        }
        if (roleRepository.findByName(Role.ERole.ROLE_ADMIN).isEmpty()) {
            roleRepository.save(Role.builder().name(Role.ERole.ROLE_ADMIN).build());
        }
    }
}