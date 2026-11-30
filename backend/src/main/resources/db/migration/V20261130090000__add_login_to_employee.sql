-- 로그인에 필요한 컬럼을 employee 테이블에 추가
-- [공부 메모] 이미 만들어진 테이블은 CREATE를 다시 하면 안 되고 ALTER TABLE로 고쳐야 함
-- (Flyway는 한 번 실행한 SQL 파일은 다시 안 돌리고, 새 버전 파일만 실행함)

-- 이미 들어있는 직원 데이터가 있을 수도 있어서 email, password는 NOT NULL을 안 붙임
-- (NOT NULL로 하면 기존 줄에 값이 없어서 에러남)
-- UNIQUE: 같은 이메일로 두 명이 가입 못 하게 막음
ALTER TABLE backend.employee
    ADD COLUMN email TEXT UNIQUE,
    ADD COLUMN password TEXT,
    ADD COLUMN role TEXT NOT NULL DEFAULT 'EMPLOYEE';

-- 테스트 계정 (프론트 목업이랑 똑같이 test@needle.com / 1234)
-- [공부 메모] 비밀번호를 '1234' 그대로 저장하면 DB가 털렸을 때 다 보임!
-- 그래서 BCrypt로 암호화한 값을 저장함. BCrypt는 되돌릴 수가 없어서
-- 로그인할 때는 입력한 비번을 똑같이 암호화해서 "맞는지만" 비교함
INSERT INTO backend.employee (name, email, password, role)
VALUES ('테스트 사용자', 'test@needle.com', '$2a$10$HhIrIqCVX/IIf7xPrv.wTuKeijfbwK45MTISzjOfhmjmxvyGdzuk.', 'EMPLOYEE');
