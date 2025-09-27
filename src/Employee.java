import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Employee {
    private String name;
    private String id;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(id, employee.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public static void main(String[] args) {
        Map<Employee, String> map = new HashMap<>();
        Employee e1 = new Employee("Ankan", "101");
        map.put(e1, "Anything");
        System.out.println(map.get(e1)); // Anything
        e1.setId("900002"); // { e1 = Anything }
        System.out.println(map.get(e1)); // Anything

        //index = hashcode % 16 = BI
    }
}
