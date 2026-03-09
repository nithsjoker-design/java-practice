package JAVA.JAVA_WHILE;

import java.util.Scanner;

public class dowhile3 {
    public static void main(String[] args) {
        int sum =0;
        int num =0;
         
        Scanner yu = new Scanner(System.in);

        do{
            sum += num;
            System.out.print("enter an integer:");
            num = yu.nextInt();
        }
        while(num>=0);
        System.out.println("the sum of all positive numbers are:" +sum);
        yu.close();
    }
    
}
