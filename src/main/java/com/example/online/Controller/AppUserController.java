package com.example.online.Controller;

import com.example.online.Model.AppUser;
import com.example.online.Service.AppUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class AppUserController {
    private final AppUserService appUserService;

    public AppUserController (AppUserService appUserService) {
        this.appUserService=appUserService;
    }
    @PostMapping("/register")
        public ResponseEntity<AppUser> register(@RequestBody AppUser user, @RequestParam String roleName) {
        AppUser savedUser = appUserService.registerUser(user , roleName);
        return ResponseEntity.ok(savedUser);
    }
    @PutMapping("/{id}/approve")
    public  ResponseEntity<AppUser> approveUser(@PathVariable Long id) {
        return ResponseEntity.ok(appUserService.approveUSer(id));
    }
    @PutMapping("/{id}/reject")
    public ResponseEntity<AppUser> rejectUser(@PathVariable Long id) {
        return ResponseEntity.ok(appUserService.rejectUser(id));
    }

    @GetMapping
    public ResponseEntity<List<AppUser>> getAllUsers() {
        return ResponseEntity.ok(appUserService.getAllUser());
    }

}
