package com.example.firstSpringProject.events;


import com.example.firstSpringProject.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Component
@RepositoryEventHandler(Student.class)
public class StudentEventHandler {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @HandleBeforeCreate
    public void handleCreateEvent(Student student ){
        student.setId(UUID.randomUUID());
        student.setPassword(passwordEncoder.encode(student.getPassword()));
    }

}
