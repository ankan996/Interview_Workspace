package Java8;

import java.util.List;

public class Student {
    private int id;
    private String name;
    private List<String> curriculum;

    public Student() {}

    public Student(int id, String name, List<String> curriculum) {
        this.id = id;
        this.name = name;
        this.curriculum = curriculum;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getCurriculum() {
        return curriculum;
    }

    public void setCurriculum(List<String> curriculum) {
        this.curriculum = curriculum;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", curriculum=" + curriculum +
                '}';
    }
}
