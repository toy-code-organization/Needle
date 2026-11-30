package com.needle.backend;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

// 직원을 DB에서 조회
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    // 진짜 SQL을 그대로 적음 -> 어떤 쿼리가 나가는지 코드에서 바로 보임
    @Query(value = "SELECT * FROM backend.employee WHERE email = :email", nativeQuery = true)

    // [공부 메모] 함수 이름만 findByEmail로 지으면 JPA가 알아서
    // "SELECT * FROM employee WHERE email = ?" 쿼리를 만들어줌 (신기함..)
    // Optional: 결과가 있을 수도 있고 없을 수도 있다는 뜻. null 대신 씀
    Optional<Employee> findByEmail(String email);
}
