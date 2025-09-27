package Collections.EngineeringDigest;

import java.util.HashMap;
import java.util.Objects;

public class HashCodeAndEqualsMethod1 {
    public static void main(String[] args) {
        HashMap<Person1, String> map = new HashMap<>();
        Person1 p1 = new Person1("Alice", 1);
        Person1 p2 = new Person1("Bob", 2);
        Person1 p3 = new Person1("Alice", 1);

        map.put(p1, "Engineer");
        map.put(p2, "Designer");
        map.put(p3, "Manager");

        System.out.println(map.size());
        System.out.println(p1);
        System.out.println(p3);
        System.out.println(map.get(p1));;
        System.out.println(map.get(p3));
    }
}

class Person1 {
    private String name;
    private int id;

    public Person1(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {
        // check if both objects are pointing towards the same address in memory
        if (this == obj) {
            return true;
        }

        // check if we are comparing the current object with null
        if (obj == null) {
           return false;
        }

        // Ensures both the objects are of the same class type
        if (getClass() != obj.getClass()) {
            return false;
        }

        Person1 other = (Person1) obj;
        return id == other.getId() && Objects.equals(name, other.getName());
    }

    @Override
    public String toString() {
        return "id: " + id + ", name: " + name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
