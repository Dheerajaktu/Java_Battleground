package scenarioBased.hashMapBased;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//Scenario A: You use a mutable custom object (e.g. an Employee class) 
// as a HashMap key, insert it, and later modify one of its fields (like employee.setName("Rahul")). 
// What happens when you call map.get(employee)?

public class HashMapDemo {

    public static void main(String[] args) {
        Map<Employee, String> map = new HashMap<>();

        Employee emp = new Employee(101, "Amit");
        System.out.println("Initial HashCode: " + emp.hashCode());

        // 1. Insert into HashMap
        map.put(emp, "Senior Developer");

        // 2. Mutate the field used in hashCode()
        emp.setName("Rahul");
        System.out.println("Mutated HashCode: " + emp.hashCode());

        // 3. Try to retrieve using the mutated object
        System.out.println("Get with mutated key: " + map.get(emp)); // Output: null

        // 4. Even creating a new object with the OLD state fails!
        Employee oldStateEmp = new Employee(101, "Amit");
        System.out.println("Get with old state key: " + map.get(oldStateEmp)); // Output: null

        // 5. Proof that the entry is still trapped inside the map (Memory Leak!)
        System.out.println("Map size: " + map.size()); // Output: 1
        System.out.println("Actual map contents: " + map);

    }

}

class Employee {
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        // Both id and name are used to compute the hash
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "'}";
    }
}