package JAVA.JAVA_WHILE;

import java.util.Scanner;

public class dowhile4 {
    public static void main(String[] args) {
        Scanner io = new Scanner(System.in);
        System.out.print("Enter a value:");
        int i =2;
        int j= io.nextInt();
        System.out.println("the multiplication of " + j+ " is ");

        do{
            System.out.print(i+ "*" +j+ "=" + (i*j));
        }
        while(j<=10);
    }
    
}
