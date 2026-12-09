package scenarioBased.newJavaBased;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Java8InterfacesStreamDemo {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Amit", "Rahul", "Ankit", "Neha", "Dheearj", "Honey", "Funny");

        // 1. Predicate: Basically it's check some condition and returns result;
        // Example - Find all the name that start from "A";
        Predicate<String> startsWithA = name -> name.startsWith("A");

        // 2. Function: Basically it's process the input and change the form;
        Function<String, String> toUpper = name -> name.toUpperCase();

        // 3. Consumer:
        Consumer<String> printName = name -> System.out.println("Selected: " + name);

        // 4. Supplier: Returns new output without input
        Supplier<String> defaultUser = () -> "Guest User";

        // Let's use all method in single stream example -

        names.stream()
                .filter(startsWithA) // Predicate
                .map(toUpper) // Function
                .forEach(printName); // Consumer

        // Supplier example:
        String result = names.stream()
                .filter(n -> n.startsWith("Z"))
                .findFirst()
                .orElseGet(defaultUser); // Supplier
        System.out.println("Fallback: " + result); // Output: Guest User
    }

}
