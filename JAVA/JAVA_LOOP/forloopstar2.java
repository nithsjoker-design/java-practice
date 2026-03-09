package JAVA_LOOP;

import java.util.Scanner;

public class forloopstar2
{
public static void main(String[] args)
{
    Scanner run = new Scanner(System.in);
    int stop = run.nextInt();

    for(int i=stop; i>=1; i-- )
{
    for(int j=1; j<=i; j++)
    {
        System.out.print("*");
    }
    System.out.println();
}
run.close();
}
}