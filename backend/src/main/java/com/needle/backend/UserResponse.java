package com.needle.backend;

// 프론트로 돌려주는 로그인 사용자 정보
// 프론트 목업(auth.js)이 { name, email, role }을 돌려줘서 모양을 똑같이 맞춤 (Login.jsx에서 user.name 씀)
// [공부 메모] Employee를 그대로 리턴하면 password까지 JSON으로 나가버림!!
// 그래서 보여줘도 되는 값만 담은 응답용 객체(DTO)를 따로 만듦
public record UserResponse(String name, String email, String role) {

    // Employee → UserResponse 로 바꿔주는 함수
    public static UserResponse from(Employee employee) {
        return new UserResponse(employee.getName(), employee.getEmail(), employee.getRole().name());
    }
}
