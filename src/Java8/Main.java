package Java8;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Student> studentList = new ArrayList<>();

        studentList.add(new Student(1, "Ankan", List.of("Java", "Python", "Math")));
        studentList.add(new Student(2,"Virat", List.of("C++", "Math", "Physics")));
        studentList.add(new Student(3, "Arindam", List.of("Java", "Data Structures", "Algorithms")));
        studentList.add(new Student(4, "Sourish", List.of("Machine Learning", "Java", "Python")));
        
        // Filter students who have "Java" in their curriculum

        List<Student> javaStudents = studentList.stream().filter(
                student -> student.getCurriculum().contains("Java")
        ).toList();
        System.out.println(javaStudents);

        // Print the list of students
        javaStudents.forEach(System.out::println);

    }
}
