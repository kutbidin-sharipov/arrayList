package models.service.lesson;

import models.Lesson;

import java.util.List;

public interface LessonServise {
    void saveLesson(Long courseId, Lesson lesson);
    List<Lesson> getAllLessonsByCourseId(Long courseId);
    Lesson getLessonById(Long courseId, Long lessonId);
    Lesson updateLesson(Long courseId, Lesson lesson);
    void deleteLesson(Long courseId, Long lessonId);
    void clearLessonsByCourseId(Long courseId);
}
