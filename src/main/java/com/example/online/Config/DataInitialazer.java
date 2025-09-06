package com.example.online.Config;

import com.example.online.Model.UserRole;
import com.example.online.Repository.UserRoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitialazer implements CommandLineRunner {
    private final UserRoleRepository userRoleRepository;

    public DataInitialazer(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }
    @Override
    public void run(String[] args) {
        if (userRoleRepository.count() == 0) {
            userRoleRepository.save(new UserRole(null , "ADMIN"));
            userRoleRepository.save(new UserRole(null,"STUDENT"));
            userRoleRepository.save(new UserRole(null , "TEACHER"));
            System.out.println("Default roles insereted into database.");
        }

    }

}
