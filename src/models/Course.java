package models;

import java.util.List;

public class Course {
    private long id;
    private String courseName;
    private String description;
    private List students;
    private List lessons;

    public Course(long id, String courseName, String description, List students, List lessons) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.students = students;
        this.lessons = lessons;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List getStudents() {
        return students;
    }

    public void setStudents(List students) {
        this.students = students;
    }

    public List getLessons() {
        return lessons;
    }

    public void setLessons(List lessons) {
        this.lessons = lessons;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", description='" + description + '\'' +
                ", students=" + students +
                ", lessons=" + lessons +
                '}';
    }
}
