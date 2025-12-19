package com.example.firstSpringProject.controller;


import com.example.firstSpringProject.ResponseDto.JwtResponseToken;
import com.example.firstSpringProject.ResponseDto.LoginRequest;
import com.example.firstSpringProject.ResponseDto.RefreshTokenRequest;
import com.example.firstSpringProject.SecurityConfig.JwtService;
import com.example.firstSpringProject.model.Student;
import com.example.firstSpringProject.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final StudentRepository studentRepository;

    public AuthController(AuthenticationManager authenticationManager, UserDetailsService userDetailsService, JwtService jwtService, StudentRepository studentRepository) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.studentRepository = studentRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmailId(), request.getPassword()));
        jwtService.generateToken(request.getEmailId(), true);
        String accessToken = jwtService.generateToken(request.getEmailId(), true);
        String refreshToken = jwtService.generateToken(request.getEmailId(), false);
        Student student = studentRepository.findByEmailId(request.getEmailId()).get();
        JwtResponseToken jwtResponseToken = new JwtResponseToken(accessToken, refreshToken, student);
        return ResponseEntity.ok(jwtResponseToken);
    }

    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
        if (jwtService.isValidateToken(request.refreshToken())) {
            String username = jwtService.getUsernamefromToken(request.refreshToken());

            String accessToken = jwtService.generateToken(username, true);
            String refreshToken = jwtService.generateToken(username, false);
            Student student = studentRepository.findByEmailId(username).get();
            JwtResponseToken jwtResponseToken = new JwtResponseToken(accessToken, refreshToken, student);
            return ResponseEntity.ok(jwtResponseToken);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Refresh Token");
    }

}
