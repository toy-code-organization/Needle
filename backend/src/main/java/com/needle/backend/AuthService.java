package com.needle.backend;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// 로그인 순서를 정하는 곳: 검증 → 직원 찾기 → 비번 확인
// [공부 메모] 직접 검사하지 않고, 담당 클래스한테 "이거 해줘" 하고 시키기만 함
@Service
public class AuthService {
    private final EmployeeRepository repository;
    private final LoginValidator loginValidator;
    private final PasswordChecker passwordChecker;

    // [공부 메모] 생성자에 적어두면 Spring이 세 개 다 알아서 넣어줌 (의존성 주입)
    public AuthService(EmployeeRepository repository,
                       LoginValidator loginValidator,
                       PasswordChecker passwordChecker) {
        this.repository = repository;
        this.loginValidator = loginValidator;
        this.passwordChecker = passwordChecker;
    }

    // 이메일/비번이 맞으면 직원을 돌려주고, 틀리면 null
    @Transactional(readOnly = true)
    public Employee login(String email, String password) {
        // ① 입력값 검사
        if (!loginValidator.isValid(email, password)) {
            return null;
        }

        // ② 이메일로 직원 찾기
        Employee employee = repository.findByEmail(email).orElse(null);
        if (employee == null) {
            return null;
        }

        // ③ 비밀번호 확인
        if (!passwordChecker.matches(password, employee.getPassword())) {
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