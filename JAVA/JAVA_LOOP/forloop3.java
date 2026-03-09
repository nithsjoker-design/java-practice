package JAVA_LOOP;

import java.util.Scanner;

public class forloop3 {
    public static void main(String [] args)
    {
        Scanner ji = new Scanner(System.in);
        System.out.println("Enter a value:");
       
        int n = ji.nextInt();
        int f=1;
        for(int i=1; i<=n; i++)
        {
           f=f*i;
        }
        System.out.println("Factorial of "+n+ " is " +f);
    }
    
}
