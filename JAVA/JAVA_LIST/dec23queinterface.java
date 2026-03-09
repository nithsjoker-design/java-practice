package JAVA_LOOP.JAVA.JAVA_LIST;

import java.util.LinkedList;
import java.util.Queue;

import javax.management.Query;

public class dec23queinterface {
    public static void main(String[] args) {
        Queue<String> neww = new LinkedList<>();
        
        neww.add("nithish");
        neww.add("sasi");
        neww.add("bala");
        neww.add("arun");
        

        boolean rremove = neww.offer("nithish");
        System.out.println("after offer method is used: " + rremove);
        System.out.println("all names:"+ neww+"\n");

        System.out.println("*******\n");

        String polll = neww.poll();
        System.out.println("poll element:" + polll);
        System.out.println("after poll method:\n" + neww);

       
    }
    
}
