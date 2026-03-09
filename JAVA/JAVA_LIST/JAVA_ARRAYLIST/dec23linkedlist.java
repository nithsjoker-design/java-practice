package JAVA.JAVA_LIST.JAVA_ARRAYLIST;
// Change Elements of a LinkedList

import java.util.LinkedList;
// Change Elements of a LinkedList

public class dec23linkedlist {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<>();
        cars.add("bmw");
        cars.add("audi");
        cars.add("honda");
        cars.add("lexus");
        cars.add("ford");

        System.out.println("1st replaced car is :" + cars.set(1, "porche"));
        System.out.println(cars.get(1));
        System.out.println("2nd replaced car is :" + cars.set(2, "hyundai"));
        System.out.println("car available: "+cars);
    }
    
}
