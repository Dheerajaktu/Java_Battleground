package coding.linkedList;

import java.util.LinkedList;

public class NewLinkedList {

    public static void main(String[] args) {
        LinkedListDemo.creteLinkedList();
    }
}

class LinkedListDemo {

    public static void creteLinkedList() {
        LinkedList<String> list = new LinkedList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        System.out.println(":: Linked List: "+ list);
    }

}