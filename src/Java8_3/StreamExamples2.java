package Java8_3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamExamples2 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student(1, "Ankan", 22, 85.5, List.of("Java", "Math", "Physics")));
        students.add(new Student(2, "Ravi", 20, 76.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Student(3, "Suman", 20, 45.0, List.of("C++", "Math", "Data Structures")));
        students.add(new Student(4, "Priya", 23, 92.0, List.of("Java", "Algorithms", "Math")));
        students.add(new Student(5, "Vikram", 21, 65.0, List.of("Python", "Machine Learning")));
        students.add(new Student(6, "Kavita", 24, 88.5, List.of("Java", "Physics", "Chemistry")));

        // 1. Filter: Students with marks > 80
        List<Student> result = students.stream().filter(student -> (student.getMarks() > 80)).toList();
        System.out.println(result);
        // 2. Map: Convert student names to uppercase
        List<String> caseConversion = students.stream().map(student -> student.getName().toUpperCase()).toList();
        System.out.println(caseConversion);
        // 3. FlatMap: Extract all subjects and remove duplicates
        Set uniqueSubjects = students.stream().flatMap(student -> student.getSubjects().stream()).collect(Collectors.toSet());
        System.out.println(uniqueSubjects);
        // 4. Sorted: Sort students by marks in descending order
        List<Student> sortedStudents = students.stream().sorted(Comparator.comparingDouble(Student::getMarks).reversed()).toList();
        System.out.println(sortedStudents);
        // 5. Collect: Students who are having Java in curriculum
        List<Student> javaStudents = students.stream().filter(student -> student.getSubjects().contains("Java")).toList();
        System.out.println(javaStudents);
        // 6. Collect: Find the average marks
        Double averageMarks = students.stream().collect(
                Collectors.averagingDouble(Student::getMarks)
        );
        System.out.println(averageMarks);
        // 7. Sorted: Find the student with the highest marks
        Student topStudent = students.stream().max(Comparator.comparing(Student::getMarks)).orElse(null);
        System.out.println(topStudent);
        // 8. GroupingBy: Filter the students grouped by age
        Map<Integer, List<Student>> groupedByAge = students.stream().collect(
                Collectors.groupingBy(Student::getAge)
        );
        System.out.println(groupedByAge);
        // 9. Match: Check if any student has marks < 70
        boolean lowScoringStudent = students.stream().anyMatch(student -> student.getMarks() < 70);
        System.out.println(lowScoringStudent);
        // 10. Limit: Get top 3 students by marks
        List<Student> top3Students = students.stream().sorted(Comparator.comparing(Student::getMarks).reversed()).limit(3).toList();
        System.out.println(top3Students);
        // 11. Skip: Skip the top 2 students by marks
        List<Student> skip2Students = students.stream().sorted(Comparator.comparing(Student::getMarks).reversed()).skip(2).toList();
        System.out.println(skip2Students);
        // 12. Filter: Only Student names whose marks > 80
        List<String> goodStudents = students.stream().filter(student -> (student.getMarks() > 80)).map(Student::getName).toList();
        System.out.println(goodStudents);
        // 13. Filter: Only Student names whose age > 22
        List<String> agedStudents = students.stream().filter(student -> (student.getAge() > 22)).map(Student::getName).toList();
        System.out.println(agedStudents);

        // ---------------- Extra Examples ----------------

        // 14. allMatch & noneMatch
        boolean allAbove50 = students.stream().allMatch(s -> s.getMarks() > 50);
        System.out.println("All students have marks > 50? " + allAbove50);

        boolean noneFailed = students.stream().noneMatch(s -> s.getMarks() < 40);
        System.out.println("No student failed? " + noneFailed);

        // 15. findFirst & findAny
        Student firstStudent = students.stream().findFirst().orElse(null);
        System.out.println("First student: " + firstStudent);

        Student anyStudent = students.stream().findAny().orElse(null);
        System.out.println("Any student: " + anyStudent);

        // 16. count
        long highScorers = students.stream().filter(s -> s.getMarks() > 80).count();
        System.out.println("Count of students with marks > 80: " + highScorers);

        // 17. distinct
        List<String> distinctSubjects = students.stream()
                .flatMap(s -> s.getSubjects().stream())
                .distinct()
                .toList();
        System.out.println("Distinct subjects: " + distinctSubjects);

        // 18. joining
        String names = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", "));
        System.out.println("All student names: " + names);

        // 19. partitioningBy
        Map<Boolean, List<Student>> partitioned = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() > 70));
        System.out.println("Partitioned students (marks > 70): " + partitioned);

        // 20. summarizingDouble
        var stats = students.stream().collect(Collectors.summarizingDouble(Student::getMarks));
        System.out.println("Summary stats: " + stats);
    }
    }


