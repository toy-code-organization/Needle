package com.needle.backend;

// 프론트에서 로그인할 때 보내는 데이터
// 프론트 Login.jsx에서 login(email, password)로 넘기니까 이름을 똑같이 맞춤
// [공부 메모] record: getter, 생성자를 자동으로 만들어주는 짧은 클래스 (Java 16부터)
// 값 담아서 전달만 하는 용도일 때 쓰기 좋음
public record LoginRequest(String email, String password) {
}
