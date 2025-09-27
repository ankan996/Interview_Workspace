package Java8_3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamMorganStanley {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Ankan", 22, 85.5, List.of("Java", "Math", "Physics")));
        students.add(new Student(2, "Ravi", 20, 76.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Student(3, "Suman", 20, 45.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Student(4, "Priya", 23, 92.0, List.of("Java", "Algorithms", "Math")));
        students.add(new Student(5, "Vikram", 21, 65.0, List.of("Python", "Machine Learning")));
        students.add(new Student(6, "Kavita", 24, 88.5, List.of("Java", "Physics", "Chemistry")));

        // 1. Filter: Students with marks > 80
        List<Student> result = students.stream().filter(
                student -> student.getMarks() > 80
        ).toList();
        System.out.println(result);

        // 2. Map: Convert student names to uppercase
        List<String> toUpperCase = students.stream().map(
                student -> student.getName().toUpperCase()
        ).toList();
        System.out.println(toUpperCase);

        // 3. FlatMap: Extract all subjects and remove duplicates
        Set<String> uniqueSubjects = students.stream().flatMap(
                student -> student.getSubjects().stream()
        ).collect(Collectors.toSet());
        System.out.println(uniqueSubjects);

        // 4. Sorted: Sort students by marks in descending order
        List<Student> sortedByMarksDESC = students.stream().sorted(
                Comparator.comparingDouble(Student::getMarks).reversed()
        ).toList();
        System.out.println(sortedByMarksDESC);

        // 5. Collect: Students who are having Java in curriculum
        List<Student> javaStudents = students.stream().filter(
                student -> student.getSubjects().contains("Java")
        ).toList();
        System.out.println(javaStudents);

        // 6. Collect: Find the average marks
        double averageMarks = students.stream().collect(
                Collectors.averagingDouble(Student::getMarks)
        );
        System.out.println(averageMarks);

        // 7. Sorted: Find the student with the highest marks
        Optional<Student> topStudent = students.stream().max(
                Comparator.comparingDouble(Student::getMarks)
        );
        System.out.println(topStudent);

        // 8. GroupingBy: Filter the students grouped by age
        Map<Integer, List<Student>> groupedByAge = students.stream().collect(
                Collectors.groupingBy(Student::getAge)
        );

        groupedByAge.forEach(
                (age, studentList) -> {
                    System.out.println("Age: " + age);
                    studentList.forEach(student -> System.out.println(" " + student));
                }
        );

        // 9. Match: Check if any student has marks < 70
        boolean hasLowMarks = students.stream().anyMatch(
                student -> student.getMarks() < 70
        );
        System.out.println(hasLowMarks);

        // 10. Limit: Get top 3 students by marks
        List<Student> top3Students = students.stream().sorted(
                Comparator.comparingDouble(Student::getMarks).reversed()
        ).limit(3).toList();
        System.out.println(top3Students);

        // 11. Skip: Skip the top 2 students by marks
        List<Student> skip2Students = students.stream().sorted(
                Comparator.comparingDouble(Student::getMarks)
        ).skip(2).toList();
        System.out.println(skip2Students);
    }
}
