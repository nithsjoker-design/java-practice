package JAVA_LOOP.JAVA.JAVA_LIST;

import java.util.LinkedList;

public class dec23linkedlist {
    public static void main(String[] args) {
        LinkedList<String> players = new LinkedList<>();
        
        players.add("nithish");
        players.addFirst("sasi");
        players.add("bala");
        players.add("arun");
        players.add(3, "kumar");
        System.out.println("all players: "+ players+"\n");
        System.out.println("******************\n");

        System.out.println("The first player in the list is: " + players.getFirst());
        System.out.println("The last player in the list is: " + players.getLast()+"\n");
        
    
        System.out.println("******************\n");
    

        System.out.println("after removal of first player: " + players.removeFirst() + "\n");
        System.out.println("balance: " + players + "\n");

        System.out.println("******************\n");

        System.out.println("after removal of last player:" + players.removeLast() + "\n");
        System.out.println("balance: "+ players + "\n");

        System.out.println("******************\n");

        players.push("new");
        players.push("new2");
        System.out.println("after push:"+players + "\n");
       
         System.out.println("******************\n");
        
        players.addLast("vijay");
        players.addLast("ajith");
        players.addLast("john");
        players.remove(0);
        System.out.println("After adding LAST players list: "+ players);
}
    
}
