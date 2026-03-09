package JAVA_LOOP.JAVA.JAVA_LIST;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class dec22list1 {
    public static void main(String[] args) {
      

    List<String> fruits= new ArrayList<>();
    fruits.add("apple");
    fruits.add("banana");
    fruits.add("grapes");
    fruits.add("goa");
 
    System.out.println(fruits);

    List<String> names= List.of("jimmy","nucky","tony");
    System.out.println(names);

    List<String> cars = Arrays.asList("bmw", "audi", "ford");
    System.out.println(cars);

    System.out.println("Fruit name:" + fruits.get(0));
    System.out.println("Person:" + names.get(0));
    System.out.println("Brand name:"+cars.get(0));

    System.out.println("length:"+names.size());
    System.out.println("length:"+cars.size());
    System.out.println("length:"+fruits.size());

    System.out.println(fruits.remove("banana"));
    System.out.println("after removing banana from fruits:" + fruits);
    System.out.println("After removing fruit, the size of fruits is:"+fruits.size());
    System.out.println(fruits.add("mango"));
    System.out.println("after adding mango top fruits:" + fruits);
    System.out.println("*************\n");

    System.out.println(fruits.isEmpty());
    System.out.println(names.isEmpty());
    System.out.println(cars.isEmpty());
    System.out.println("*************\n");
    

    System.out.println(fruits.contains("apple"));
    System.out.println(names.contains("tony"));
    System.out.println(cars.contains("honda"));
    System.out.println("*************\n");

    System.out.println(fruits.indexOf("goa"));
    System.out.println(cars.indexOf("audi"));
    System.out.println(names.indexOf("nucky"));

   String you ="hello the, john, john the is* sick";
   int D = you.lastIndexOf("john");
   System.out.println("Last index of 'john':" + D);
   System.out.println("Index value of john:"+you.indexOf("john"));

   String replace = fruits.set(1,"kiwi");
   System.out.println("the replaced fruits list is:" + fruits);

   String[] changetoarray = fruits.toArray(new String[0]);
   System.out.println("fruits list changed into array" + Arrays.toString(changetoarray));

    fruits.clear();
    System.out.println("After clearing fruits list:" + fruits);
    names.clear();
    System.out.println("After clearing names listy:"+ names);
    cars.clear();
    System.out.println("After clearing cars list:" + cars);
}
}
