import models.Course;
import models.Lesson;
import models.db.Database;
import models.service.lesson.LessonServise;
import models.service.lesson.LessonServiseimpl;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Database database = new Database(
                List.of(new Lesson(1L, "Array List", 2),
                        new Lesson(2L, "LikedList", 3)
                );

    LessonServise lessonServise = new LessonServiseimpl(database);
    lessonServise.saveLesson(new Lesson(23L,"ArrayList",123,));
}
}