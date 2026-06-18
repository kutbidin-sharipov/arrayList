package models.service.student;

import models.Student;

import java.util.List;

public interface StudentServise {
    String saveStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Student updateStudent(Long id, Student student);
    String deleteStudent(Long id);
    void assignStudentToCourse(Long studentId, Long courseId);
}
