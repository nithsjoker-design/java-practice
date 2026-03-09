package JAVA_LOOP;

import java.util.Scanner;

public class forloopstar1 {
    public static void main(String [] args)
    {
        Scanner dd = new Scanner(System.in);
         System.out.print("enter a value:");
          int jj = dd.nextInt();

         for(int i=1; i<=jj; i++)
         {
            for(int j=1; j<=i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
         }
         dd.close();
    }
    
}
