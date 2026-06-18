import java.util.ArrayList;

public class Student {
    private String name;
    private int age;
    private String  group;

    public Student(String name, int age, String  group) {
        this.name = name;
        this.age = age;
        this.group = group;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", group='" + group + '\'' +
                '}';
    }
}


//ArrayList<Student> students = new ArrayList<>();
//Student student = new Student("Kenje",26,"JAVa");
//        students.add(student);
//        students.add(new Student("Kutbidin",18,"JAVA"));
//        students.add(new Student("Jodar",20,"JAVA"));
//        students.add(new Student("Askat",21,"JS"));
//        students.add(new Student("Baitik",22,"JAVA"));
//        students.add(new Student("Albina",23,"JAVA"));
//        students.add(new Student("Saparguk",24,"JAVA"));
//        for (Student s : students){
//        System.out.println(s);
//        }
//ArrayList<Student> javaStudents = new ArrayList<>();
//ArrayList<Student> jsStudents = new ArrayList<>();
//
//        for ( Student s : students){
//        if (s.getGroup().equals("Js")){
//        jsStudents.add(s);
//            }else {
//                    javaStudents.add(s);
//            }
//                    }
//ArrayList<Student> students1 = new ArrayList<>();
//        for (Student s : students){
//        if (s.getAge()> 19 || s.getAge() < 23){
//        students1.add(s);
//            }
//                    System.out.println(students1);
//        }
//
//                }
//public static ArrayList<Student> getStudentsWithGroup(ArrayList<Student>students) {
//    ArrayList<Student> jsStudents = new ArrayList<>();
//
//    for (Student s : students) {
//        if (s.getGroup().equals("Js")) {
//            jsStudents.add(s);
//        }
//    }
//    return jsStudents;
//}
//
//}
