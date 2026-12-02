
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;
import com.example.demo.Model.StudentEntity;
import com.example.demo.Repository.StudentRepository;

@Component
public class StudentDAO {
    private final StudentRepository repository;

    public StudentDAO(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentEntity save(StudentEntity student) {
        return repository.save(student);
    }

    public List<StudentEntity> findAll() {
        return repository.findAll();
    }

    public Optional<StudentEntity> findById(int id) {
        return repository.findById(id);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }

    public boolean emailExistsForOtherStudent(String email, int id) {
        return repository.existsByEmailAndIdNot(email, id);
    }

    public List<StudentEntity> findByDepartment(String department) {
        return repository.findByDepartmentIgnoreCase(department);
    }

    public List<StudentEntity> findByFeeStatus(String status) {
        return repository.findByFeeStatusIgnoreCase(status);
    }
}
