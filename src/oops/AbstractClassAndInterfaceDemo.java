package oops;

public class AbstractClassAndInterfaceDemo {

    public static void main(String[] args) {
        ElectricCar ec = new ElectricCar();   
        
        ec.start();
        ec.fuelType();
        ec.charge();

        
    }
}

abstract class Vehicle {

    //concrete method
    void start() {
        System.out.println("Vehicle is starting");

    }

    //abstract method
    abstract void fuelType();
}

interface Electric{
    void charge();
}


class ElectricCar extends  Vehicle implements Electric{

    void fuelType(){
        System.out.println("Fuel type is Petrol...");
    }

    public void charge(){
          System.out.println("Car is charging...");
    }
}
