package com.example.firstSpringProject.ResponseDto;

import com.example.firstSpringProject.model.Student;

public record JwtResponseToken(String accessToken, String refreshToken, Student student) {

}
