package Collections.Old;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CustomStudent {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Alice", 3.5));
        students.add(new Student("Bob", 3.7));
        students.add(new Student("Charlie", 3.5));
        students.add(new Student("Akshit", 3.9));
        System.out.println("Printing students in desc based on GPA");
        List<Student> sortedByGPADESC = students.stream().sorted(Comparator.comparing(Student::getGpa).reversed()).toList();
        for (Student s : sortedByGPADESC) {
            System.out.println(s.getName() + " : " + s.getGpa());
        }
        System.out.println("Printing students in desc based on name");
        List<Student> sortedByNameDESC = students.stream().sorted(Comparator.comparing(Student::getName)).toList();
        sortedByNameDESC.forEach(s -> System.out.println(s.getName() + " : " + s.getGpa()));
    }
}
