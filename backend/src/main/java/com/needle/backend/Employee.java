package com.needle.backend;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// DB의 직원(employee) 한 명을 표현
// [공부 메모] Document.java랑 똑같은 방식! @Entity 붙이면 테이블 한 줄 = 객체 하나
@Entity
@Table(name = "employee", schema = "backend")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, columnDefinition = "text")
    private String name;

    // [공부 메모] application.yml에 ddl-auto: validate라서
    // 여기 컬럼이랑 DB 컬럼이 안 맞으면 서버가 아예 안 켜짐 → SQL 파일이랑 꼭 맞추기
    @Column(unique = true, columnDefinition = "text")
    private String email;

    // 암호화된(BCrypt) 비밀번호가 들어있음. 절대 응답으로 내보내면 안 됨!
    @Column(columnDefinition = "text")
    private String password;

    @Column(nullable = false, columnDefinition = "text")
    private String role;

    // JPA가 객체를 만들 때 쓰는 기본 생성자
    protected Employee() {
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}
