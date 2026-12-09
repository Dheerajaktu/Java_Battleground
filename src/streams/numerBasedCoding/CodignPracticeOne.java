package streams.numerBasedCoding;

import java.sql.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CodignPracticeOne {
    public static void main(String[] args) {
        solveOne();
    }

    // 1: Find duplicate
    public static void solveOne() {
        List<Integer> list = Arrays.asList(10, 20, 10, 30, 40, 20);
        HashSet<Integer> seen = new HashSet<>();
        List<Integer> duplicates = list.stream().filter(num -> !seen.add(num)).collect(Collectors.toList());
        System.out.println("===1: Duplicate Element:: " + duplicates);
        solveTwo();
    }

    // 2: Second Highest Number
    public static void solveTwo() {
        List<Integer> list = Arrays.asList(5, 12, 8, 20, 20, 15);

        Integer number = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(null);
        System.out.println("===2: Second Highest Element:: " + number);
        solveThree();
    }

    // 3: Find Even and Odd
    public static void solveThree() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        Map<String, List<Integer>> evenOddMap = numbers.stream()
                .collect(Collectors.groupingBy(n -> (n % 2 == 0) ? "Even" : "Odd"));
        System.out.println("===3: Odd/Even:: " + evenOddMap);
        solveFour();

    }

    // 4: Department-wise Highest Salary Employee (groupingBy + maxBy)
    public static void solveFour() {
        List<Emp> employees = Arrays.asList(
                new Emp(1, "Rahul", "IT", 60000),
                new Emp(2, "Amit", "IT", 90000),
                new Emp(3, "Priya", "HR", 50000),
                new Emp(4, "Neha", "HR", 75000),
                new Emp(5, "Vikas", "Finance", 80000),
                new Emp(6, "Rohit", "Finance", 95000));

        Map<String, Optional<Emp>> result = employees.stream().collect(
                Collectors.groupingBy(
                        Emp::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Emp::getSalary))));
        System.out.println("===4: Dept Wise Highest Sal:: " + result);

    }

}

class Emp {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Emp(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}