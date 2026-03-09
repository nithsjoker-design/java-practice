package JAVA_LOOP.JAVA.JAVA_LIST.JAVA_ARRAYLIST;
//arraylist using for loop
import java.util.ArrayList;
import java.util.List;

public class dec23arraylistusingforloop {
    public static void main(String[] args) {
        List<Integer> name = new ArrayList<>();
        name.add(10);
        name.add(20);
        name.add(30);

        for(int i=0; i<name.size(); i++)
        {
            System.out.println("The element at " + i+ " index is " + name.get(i));
        }
    }
    
}
