package com.akilan.ats_backend.service;

import com.akilan.ats_backend.Dto.Request.RegisterRequestDto;
import com.akilan.ats_backend.Dto.Response.UserResponseDto;
import com.akilan.ats_backend.Entity.Role;
import com.akilan.ats_backend.Entity.Users;
import com.akilan.ats_backend.Repo.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsersService {

    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ApplicantService applicantService;

    public ResponseEntity<String> registerUser(RegisterRequestDto dto) {
        if (usersRepository.existsByUsername(dto.getUserName())) {
            return ResponseEntity.badRequest().body("Username is already taken!");
        }
        if (usersRepository.existsByEmail(dto.getEmail())) {
            return ResponseEntity.badRequest().body("Email is already taken!");
        }

        Users user = new Users();
        user.setUsername(dto.getUserName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        user.setRole(Role.ROLE_USER);

        usersRepository.save(user);
//        applicantService.createApplicantForUser(user);
        return ResponseEntity.ok("User registered successfully");
    }

    public ResponseEntity<UserResponseDto> getLoggedInUserProfile() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = (Users) usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserResponseDto dto = new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole()
        );

        return ResponseEntity.ok(dto);
    }

    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        List<UserResponseDto> users = usersRepository.findAll().stream()
                .map(u -> new UserResponseDto(u.getId(), u.getUsername(), u.getEmail(), u.getRole()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }
}
