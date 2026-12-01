package com.needle.backend;

import org.springframework.stereotype.Component;

// 로그인 입력값이 제대로 들어왔는지만 검사하는 곳
// [공부] DB도, 암호화도 몰라도 되는 "형식 검사"만 여기로 뺌
// @Component: Spring이 이 객체를 만들어서 필요한 곳에 넣어줌
// (@Service랑 거의 같은데 더 일반적인 이름)
@Component
public class LoginValidator {
    // 이메일, 비번 둘 다 들어왔으면 true
    public boolean isValid(String email, String password) {
        return isNotBlank(email) && isNotBlank(password);
    }

    // null이거나 공백만 있으면 false
    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }
}
