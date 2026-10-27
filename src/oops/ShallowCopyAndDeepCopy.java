package oops;

import java.util.*;

public class ShallowCopyAndDeepCopy {

    public static void main(String[] args) {
        Employee e1 = new Employee(101, new ArrayList<>(List.of("Java")));

        // Shallow copy
        Employee e2 = new Employee(e1.id, e1.skills);

        e2.skills.add("React.js");

        System.out.println("e1:: " + e1.skills);
        System.out.println("e2:: " + e2.skills);

        /*
         * NOTE - in shallow copy we creates new object but may share nested objects.
         */

        // Deep Copy
        EmployeeNew en1 = new EmployeeNew(102, new ArrayList<>(List.of("Machine Learning")));

        EmployeeNew en2 = en1.deepCopy();

        en2.skills.add("Spring");

        System.out.println("en1:: " + en1.skills);
        System.out.println("en2:: " + en2.skills);
    }

}

class Employee {
    int id;
    List<String> skills;

    Employee(int id, List<String> skills) {
        this.id = id;
        this.skills = skills;
    }
}

class EmployeeNew {
    int id;
    List<String> skills;

    EmployeeNew(int id, List<String> skills) {
        this.id = id;
        this.skills = skills;
    }

    // Deep copy for this class's List field
    EmployeeNew deepCopy() {
        return new EmployeeNew(
                this.id,
                new ArrayList<>(this.skills));
    }
}