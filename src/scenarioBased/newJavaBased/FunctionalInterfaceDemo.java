package scenarioBased.newJavaBased;

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {
        Demo.showStaticType();//Calling static method;

        //Lambda Expression Here;
        Demo addition = (a, b) -> a + b;
        Demo multiplication = (a, b) -> a * b;

        //Calling default method here;
        addition.showType();
        multiplication.showType();
    }
}

/**
 * Demo
 */

@FunctionalInterface
interface Demo {
    int operate(int a, int b);

    default void showType() {
        System.out.println("==Default Method===");
    }

    static void showStaticType() {
        System.out.println("==Show Static Type Method===");
    }

}