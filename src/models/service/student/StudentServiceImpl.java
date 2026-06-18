package models.service.student;

import exceptions.NotFoundException;
import models.Student;
import models.db.Database;

import java.util.List;

public class StudentServiceImpl implements StudentServise {
    private Database database;

    public StudentServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String saveStudent(Student student) {
        database.getStudents().add(student);
        return "saved";
    }

    @Override
    public List<Student> getAllStudents() {
        return database.getStudents();
    }

    @Override
    public Student getStudentById(Long id) {
        for (Student student : database.getStudents()) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new NotFoundException("Book with id: " + id + " not found");
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        for (Student s : database.getStudents()) {
            if (s.getId() == id) {
                s.setFullName(student.getFullName());
                s.setEmail(student.getEmail());
                s.setGender(student.getGender());
                s.setId(student.getId());
                return s;
            }
        }
        throw new NotFoundException("Reader with id: " + id + " not found");
    }

    @Override
    public String deleteStudent(Long id) {
        for (Student student : database.getStudents()) {
            if (student.getId() == id) {
                database.getStudents().remove(student);
            }
        }
        return "";
    }

    @Override
    public void assignStudentToCourse(Long studentId, Long courseId) {
        for (Student student : database.getStudents()) {
            if (student.getId() == studentId) {
                database.getStudents().remove(student);
            }
        }
    }
}
