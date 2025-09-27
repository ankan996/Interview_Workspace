package Collections.EngineeringDigest;

import java.util.HashMap;
import java.util.Objects;

public class HashCodeAndEqualsMethod {
    public static void main(String[] args) {
        HashMap<Person, String> map = new HashMap<>();
        Person p1 = new Person("Alice", 1);
        Person p2 = new Person("Bob", 2);
        Person p3 = new Person("Alice", 1);

        map.put(p1, "Engineer");
        map.put(p2, "Designer");
        map.put(p3, "Manager");

        System.out.println("Hashmap Size: " + map.size());

        System.out.println("Value for p1: " + map.get(p1));
        System.out.println("Value for p2: " + map.get(p2));
        System.out.println("Value for p3: " + map.get(p3));


        /*HashMap<String, Integer> map1 = new HashMap<>();
        map1.put("Shubham", 90);
        map1.put("Neha", 92);
        map1.put("Shubham", 99);*/
    }
}

class Person {
    private String name;
    private int id;

    @Override
    public int hashCode() {
        return Objects.hash(name, id);
    }

    @Override
    public boolean equals(Object obj) {

        // reference equality check
        // If both references point to the exact same object in memory, they are equal → no need to compare fields.
        if (this == obj) {
            return true;
        }

        // If you’re comparing to null, always return false.
        if (obj == null) {
            return false;
        }

        // Ensures both objects are of the same class type.
        if (getClass() != obj.getClass()) {
            return false;
        }

        Person other = (Person) obj;
        return id == other.getId() && Objects.equals(name, other.getName());
    }

    @Override
    public String toString() {
        return "id : " + id + ", name: " + name;
    }

    public Person(String name, int id) {
        this.name = name;
        this.id = id;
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