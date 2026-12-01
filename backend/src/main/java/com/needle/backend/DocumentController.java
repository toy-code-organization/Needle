package com.needle.backend;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.multipart.MultipartFile;

// 문서 관련 HTTP 요청을 처리
@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final DocumentService service;
    private final AuthorizationService authorizationService;

    public DocumentController(DocumentService service, AuthorizationService authorizationService) {
        this.service = service;
        this.authorizationService = authorizationService;
    }

    // multipart 요청의 file 항목을 받아 문서를 저장
    // [공부 메모] 업로드는 문서를 관리하는 MANAGER와 ADMIN만 할 수 있게 확인
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Document upload(
            @RequestPart("file") MultipartFile file,
            @SessionAttribute(name = SessionConst.LOGIN_EMPLOYEE_ID, required = false) Integer employeeId) {
        authorizationService.requireAnyRole(employeeId, Role.MANAGER, Role.ADMIN);
        return service.upload(file);
    }

    // 저장된 문서 목록을 반환
    // 로그인한 사용자는 역할과 상관없이 문서를 조회할 수 있음
    @GetMapping
    public List<Document> list(
            @SessionAttribute(name = SessionConst.LOGIN_EMPLOYEE_ID, required = false) Integer employeeId) {
        authorizationService.requireLogin(employeeId);
        return service.findAll();
    }
}
