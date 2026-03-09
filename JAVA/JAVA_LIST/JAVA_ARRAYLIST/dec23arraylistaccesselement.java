package JAVA_LOOP.JAVA.JAVA_LIST.JAVA_ARRAYLIST;

import java.util.ArrayList;
import java.util.List;
//Access LinkedList elements

public class dec23arraylistaccesselement {
    public static void main(String[] args) {
        List<String> name = new ArrayList<>();

        name.add("english");
        name.add("MATHS");
        name.add("science");
        name.add("tamil");
        name.add("social");

        System.out.println("accessed element is: " +name.get(0));
       }
    
}
