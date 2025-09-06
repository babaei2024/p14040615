package com.example.online.Service;

import com.example.online.Model.AppUser;
import com.example.online.Model.UserRole;
import com.example.online.Model.UserStatus;
import com.example.online.Repository.AppUserRepository;
import com.example.online.Repository.UserRoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserService {
    private final AppUserRepository appUserRepository;
    private final UserRoleRepository userRoleRepository;

    public AppUserService(AppUserRepository appUserRepository, UserRoleRepository userRoleRepository) {
        this.appUserRepository = appUserRepository;
        this.userRoleRepository = userRoleRepository;
    }

    public AppUser registerUser(AppUser user, String roleName) {
        if (appUserRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email is Doplicated");
        }

        UserRole role = userRoleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("find not role"));

        user.setStatus(UserStatus.PENDING);
        user.setRole(role);

        return appUserRepository.save(user);

    }
        public List<AppUser> getAllUser() {
            return appUserRepository.findAll();
        }
        public AppUser approveUSer (Long userId){
            AppUser user = appUserRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("not find user"));
            user.setStatus(UserStatus.APPROVED);
            return appUserRepository.save(user);
        }
        public AppUser rejectUser (Long userId){
            AppUser user = appUserRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("not find USer"));
            user.setStatus(UserStatus.REJECTED);
            return appUserRepository.save(user);
        }

    }


