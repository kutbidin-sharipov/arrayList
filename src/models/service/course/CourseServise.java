package models.service.course;

import models.Course;

import java.util.List;

public interface CourseServise {
    String saveCourses(Course courses);
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    Course updateCourse(Long id, Course course);
    String deleteCourse(Long id);

}
