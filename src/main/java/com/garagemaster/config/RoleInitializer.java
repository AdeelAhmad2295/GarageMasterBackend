package com.garagemaster.config;

import com.garagemaster.dao.RoleRepository;
import com.garagemaster.entity.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RoleInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;

    public RoleInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.findByName("User").isEmpty()) {
            roleRepository.save(Role.builder().name("User").build());
        }
        if (roleRepository.findByName("Admin").isEmpty()) {
            roleRepository.save(Role.builder().name("Admin").build());
        }
    }
}
