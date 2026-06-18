package models.service.course;

import models.Course;
import models.db.Database;
import exceptions.NotFoundException;

import java.util.List;

public class CourseServiseimpl implements CourseServise {
    private Database database;

    public CourseServiseimpl(Database database) {
        this.database = database;
    }

    @Override
    public String saveCourses(Course courses) {
        database.getCourses().add(courses);
        return "saved";
    }

    @Override
    public List<Course> getAllCourses() {
        return database.getCourses();
    }

    @Override
    public Course getCourseById(Long id) {
        for (Course cours : database.getCourses()) {
            if (cours.getId() == id){
                return cours;
            }
        }
        throw new NotFoundException("Book with id: "+id+" not found");
    }

    @Override
    public Course updateCourse(Long id, Course course) {
        for (Course c : database.getCourses()){
            if (c.getId() == id){
                c.setCourseName(course.getCourseName());
                c.setId(course.getId());
                return c;
            }
        }
        throw new NotFoundException("Reader with id: "+id+" not found");
    }

    @Override
    public String deleteCourse(Long id) {
        for (Course course : database.getCourses()) {
            if (course.getId() == id) {
                database.getCourses().remove(course);
            }
        }
        return "";
    }
}

