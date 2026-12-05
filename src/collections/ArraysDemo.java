package collections;

public class ArraysDemo {
    public static void main(String[] args) {

        User [] arr = new User[3];

        arr[0] = new User("Dheeraj");
        arr[1] = new User("Manish");
        arr[2] = new User("Tomato");


        for(User obj: arr){
            System.out.println("==::"+ obj.getName());
        }        
    }
}

/**
 * InnerArraysDemo
 */
class User {
    private String name;
    User(String name) {
        this.name = name;
    }
    public String getName(){
        return name;
    }
}



