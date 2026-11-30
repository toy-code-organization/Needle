package com.needle.backend;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

// 로그인 / 내 정보 / 로그아웃 요청을 받는 곳
// 프론트 Login.jsx 화면에서 이메일/비번 입력 → 지금은 auth.js 목업이 대신 처리 중
// 백엔드가 생기면 /api/auth/login 으로 요청하면 됨 (client.js의 BASE_URL이 /api라서)
//
// [공부 메모] 세션 로그인 정리
// - 세션 = 서버가 "누가 로그인했는지" 기억해두는 저장공간 (사람마다 하나씩)
// - 세션을 만들면 Spring(Tomcat)이 응답에 JSESSIONID 쿠키를 알아서 붙여줌
// - 브라우저는 다음 요청부터 그 쿠키를 같이 보내고, 서버는 쿠키로 그 사람 세션을 찾음
// - 그래서 세션 관련 라이브러리를 따로 안 깔아도 됨!
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    // 세션에 저장할 때 쓰는 이름표. 오타 나면 못 찾으니까 상수로 만들어둠
    private static final String LOGIN_EMPLOYEE_ID = "LOGIN_EMPLOYEE_ID";

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // 로그인
    // [공부 메모] @RequestBody: 프론트가 보낸 JSON을 LoginRequest 객체로 바꿔줌
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request) {
        Employee employee = authService.login(loginRequest.email(), loginRequest.password());

        // 틀리면 401(인증 실패). 프론트에서 이 글자를 에러 메시지로 보여줌
        if (employee == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        // [공부 메모] 로그인 전에 쓰던 세션이 있으면 버리고 새로 만듦
        // 안 그러면 누가 미리 심어둔 세션 ID로 로그인 상태를 훔쳐갈 수 있대 (세션 고정 공격)
        HttpSession oldSession = request.getSession(false);
        if (oldSession != null) {
            oldSession.invalidate();
        }

        // getSession(): 세션이 없으면 새로 만들어줌 → 이때 JSESSIONID 쿠키가 발급됨
        HttpSession session = request.getSession();
        // 세션에는 비번 말고 id만 저장 (필요할 때 DB에서 다시 찾으면 됨)
        session.setAttribute(LOGIN_EMPLOYEE_ID, employee.getId());

        return ResponseEntity.ok(UserResponse.from(employee));
    }

    // 내 정보 (새로고침했을 때 "나 로그인돼 있어?" 물어보는 곳)
    // [공부 메모] @SessionAttribute: 세션에서 값을 바로 꺼내줌
    // required = false 안 붙이면 로그인 안 한 사람이 올 때 에러가 나서 붙임
    @GetMapping("/me")
    public ResponseEntity<?> me(@SessionAttribute(name = LOGIN_EMPLOYEE_ID, required = false) Integer employeeId) {
        if (employeeId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("로그인이 필요합니다.");
        }

        Employee employee = authService.findById(employeeId);
        // 세션은 있는데 그 사이 직원이 DB에서 지워진 경우
        if (employee == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("로그인이 필요합니다.");
        }

        return ResponseEntity.ok(UserResponse.from(employee));
    }

    // 로그아웃
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {
        // getSession(false): 세션이 없으면 새로 만들지 말고 null 줘 (로그아웃인데 새로 만들면 이상함)
        HttpSession session = request.getSession(false);
        if (session != null) {
            // 세션 통째로 삭제 → 쿠키가 남아 있어도 이제 아무도 아님
            session.invalidate();
        }
        // 204: 성공했는데 돌려줄 내용은 없음 (프론트 client.js에서 204면 null 처리함)
        return ResponseEntity.noContent().build();
    }
}
