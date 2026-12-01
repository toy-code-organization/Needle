package com.needle.backend;

import java.util.Arrays;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// 세션에 저장된 로그인 정보와 직원의 역할을 확인하는 곳
@Service
public class AuthorizationService {
    private final AuthService authService;

    public AuthorizationService(AuthService authService) {
        this.authService = authService;
    }

    // [공부 메모] 세션에 id가 있어도 직원이 삭제됐을 수 있어서 DB에서 한 번 더 확인
    public Employee requireLogin(Integer employeeId) {
        if (employeeId == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        Employee employee = authService.findById(employeeId);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }

        return employee;
    }

    // 필요한 역할 중 하나라도 가지고 있는지 확인
    public Employee requireAnyRole(Integer employeeId, Role... allowedRoles) {
        Employee employee = requireLogin(employeeId);

        // [공부 메모] role은 DB에서 읽어온 최신 값으로 검사해서 권한 변경도 바로 반영
        boolean hasPermission = Arrays.asList(allowedRoles).contains(employee.getRole());
        if (!hasPermission) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "이 기능을 사용할 권한이 없습니다.");
        }

        return employee;
    }
}
