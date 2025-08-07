package com.akilan.ats_backend.controller;
import com.akilan.ats_backend.Dto.Request.RegisterRequestDto;
import com.akilan.ats_backend.Dto.Response.UserResponseDto;
import com.akilan.ats_backend.service.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UsersController {

    @Autowired
    private UsersService usersService;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody RegisterRequestDto dto) {
        return usersService.registerUser(dto);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getMyProfile() {
        return usersService.getLoggedInUserProfile();
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return usersService.getAllUsers();
    }
}
