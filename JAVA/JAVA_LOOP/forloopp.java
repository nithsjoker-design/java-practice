package JAVA_LOOP;

import java.util.Scanner;

public class forloopp {
    @SuppressWarnings("resource")
    public static void main(String[] args)
    {
        Scanner hh = new Scanner(System.in);
        System.out.print("Enter a value:");
        int lol = hh.nextInt();

        for(int i=1; i<=lol; i++)
        {
           System.out.println("  "+i);
        }
    }
    
}

