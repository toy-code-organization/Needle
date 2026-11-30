package com.needle.backend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

// 비밀번호가 맞는지 비교만 하는 곳
// [공부] BCrypt를 쓰는 곳을 여기 한 군데로 모아둠
// 나중에 Argon2 같은 다른 방식으로 바꿔도 이 파일만 고치면 됨!
@Component
public class PasswordChecker {
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 입력한 비번(raw)과 DB의 암호화된 비번(encoded)이 맞으면 true
    public boolean matches(String rawPassword, String encodedPassword) {
        // 비번이 등록 안 된 직원이면 무조건 실패
        if (encodedPassword == null) {
            return false;
        }
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
