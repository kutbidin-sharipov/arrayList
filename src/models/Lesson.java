package models;

public class Lesson {
    private Long id;
    private String lessonName;
    private int duration;

    public Lesson(Long id, String lessonName, int duration) {
        this.id = id;
        this.lessonName = lessonName;
        this.duration = duration;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLessonName() {
        return lessonName;
    }

    public void setLessonName(String lessonName) {
        this.lessonName = lessonName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + id +
                ", lessonName='" + lessonName + '\'' +
                ", duration=" + duration +
                '}';
    }
}
