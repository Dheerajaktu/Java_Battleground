package newFeatures;

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

        Calculate calculate = (a, b) -> (a + b);

        System.out.println(calculate.add(5, 10));

    }

}

interface Calculate {
    int add(int a, int b);
}

/* Types of Built in Functional interface */

/*
1 - Predicate<T> - Test a condition and return boolean --> n -> n+10;

2 - Function<T, R> - Takes a input and return result --> s -> s.length();

3 - Consumer<T>  - Takes input returns nothing --> s -> System.out.println(s);

4 - Supplier<T> - Supply values without input --> () -> "Hello";


*/
