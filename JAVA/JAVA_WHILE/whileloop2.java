package JAVA_WHILE;

import java.util.Scanner;

public class whileloop2 {
    
    public static void main(String[] args)
    {
         int y = 0;
        Scanner ip = new Scanner(System.in);
        System.out.println("Enter an number:");

        int op = ip.nextInt();
        while(op>=0)
        {
            y += op;
            System.out.println("enter a number:");
            op = ip.nextInt(); 
        }
        System.out.println("Sum of two numbers:"+y);
        ip.close();
            
    }
    
}
