package com.example.firstSpringProject.SecurityConfig;

import com.example.firstSpringProject.exception.ResourceNotFoundException;
import com.example.firstSpringProject.model.Student;
import com.example.firstSpringProject.repository.StudentRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class UserService implements UserDetailsService {

    private final StudentRepository studentRepository;

    UserService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = studentRepository.findByEmailId(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found " + username));

        return new CustomUserDetails(student);
    }
}
