package models.service.lesson;

import exceptions.NotFoundException;
import models.Lesson;
import models.db.Database;

import java.util.List;

public class LessonServiseimpl implements LessonServise{
    private Database database;

    public LessonServiseimpl(Database database) {
        this.database = database;
    }

    @Override
    public void saveLesson(Long courseId, Lesson lesson) {
        database.getLessons().add(lesson);
    }

    @Override
    public List<Lesson> getAllLessonsByCourseId(Long courseId) {
        return database.getLessons();
    }

    @Override
    public Lesson getLessonById(Long courseId, Long lessonId) {
        for (Lesson lesson : database.getLessons()){
///ушу жер
            if (lesson.getId()==lessonId){
                return lesson;
            }
        }
        throw new NotFoundException("Reader with id: "+courseId+" not found");
    }

    @Override
    public Lesson updateLesson(Long courseId, Lesson lesson) {
        for (Lesson l : database.getLessons()){
            if (l.getId()==courseId){
                l.setId(lesson.getId());
                l.setLessonName(lesson.getLessonName());
                l.setDuration(lesson.getDuration());
            }
        }
        throw new NotFoundException("Reader with id: "+courseId+" not found");
    }

    @Override
    public void deleteLesson(Long courseId, Long lessonId) {
        for (Lesson lesson : database.getLessons()) {
            if (lesson.getId()== courseId){
                database.getLessons().remove(lesson);
            }
        }
    }

    @Override
    public void clearLessonsByCourseId(Long courseId) {
        for (Lesson lesson : database.getLessons()) {
            if (lesson.getId() == courseId){
                database.getLessons().remove(lesson);
            }
        }
    }
}
