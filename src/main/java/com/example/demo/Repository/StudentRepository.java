
package com.example.demo.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Model.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, int id);
    List<StudentEntity> findByDepartmentIgnoreCase(String department);
    List<StudentEntity> findByFeeStatusIgnoreCase(String feeStatus);
}
