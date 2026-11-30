package com.needle.backend;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 로그인할 때 이메일/비밀번호가 맞는지 확인하는 곳
// [공부 메모] Controller는 요청 받기만, 실제 확인하는 일은 Service가 함 (DocumentService처럼)
@Service
public class AuthService {
    private final EmployeeRepository repository;
    // BCrypt 비밀번호 비교 도구
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // 이메일/비번이 맞으면 직원을 돌려주고, 틀리면 null
    @Transactional(readOnly = true)
    public Employee login(String email, String password) {
        if (email == null || email.isBlank() || password == null || password.isBlank()) {
            return null;
        }

        // 이메일로 직원 찾기. 없으면 null
        Employee employee = repository.findByEmail(email).orElse(null);
        if (employee == null || employee.getPassword() == null) {
            return null;
        }

        // [공부 메모] DB에는 암호화된 비번만 있어서 equals로 비교하면 무조건 틀림!
        // matches(입력한 비번, DB에 있는 암호화된 비번)으로 비교해야 함
        if (!passwordEncoder.matches(password, employee.getPassword())) {
            return null;
        }

        return employee;
    }

    // 세션에 저장해둔 id로 직원 찾기 (새로고침했을 때 /me에서 씀)
    @Transactional(readOnly = true)
    public Employee findById(Integer id) {
        return repository.findById(id).orElse(null);
    }
}
