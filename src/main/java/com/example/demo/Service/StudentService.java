
package com.example.demo.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.DAO.StudentDAO;
import com.example.demo.Model.StudentEntity;

@Service
public class StudentService {
    private final StudentDAO dao;

    public StudentService(StudentDAO dao) {
        this.dao = dao;
    }

    public StudentEntity addStudent(StudentEntity student) {
        if (dao.emailExists(student.getEmail()))
            throw new RuntimeException("Email already exists");
        return dao.save(student);
    }

    public List<StudentEntity> getAllStudents() {
        return dao.findAll();
    }

    public StudentEntity getStudent(int id) {
        return dao.findById(id)
            .orElseThrow(() -> new RuntimeException("Student not found"));
    }

    public StudentEntity updateStudent(int id, StudentEntity student) {
        StudentEntity old = getStudent(id);

        if (dao.emailExistsForOtherStudent(student.getEmail(), id))
            throw new RuntimeException("Email already exists");

        old.setStudentName(student.getStudentName());
        old.setEmail(student.getEmail());
        old.setPhoneNumber(student.getPhoneNumber());
        old.setDepartment(student.getDepartment());
        old.setYear(student.getYear());
        old.setAdmissionDate(student.getAdmissionDate());
        old.setFeeStatus(student.getFeeStatus());

        return dao.save(old);
    }

    public String deleteStudent(int id) {
        getStudent(id);
        dao.delete(id);
        return "Student deleted successfully";
    }

    public List<StudentEntity> getByDepartment(String department) {
        return dao.findByDepartment(department);
    }

    public List<StudentEntity> getByFeeStatus(String status) {
        return dao.findByFeeStatus(status);
    }
}
