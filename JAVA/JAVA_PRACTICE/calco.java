import java.util.Scanner;

public class calco
{
    public static void main(String[] args)
    {
         
        Scanner sr = new Scanner(System.in); 
        System.out.println("Enter value for a: ");
        int num1=sr.nextInt();
      
        System.out.println("Enter value for b:");
        int num2=sr.nextInt();
        
        int sumno= num1+ num2;
        int subno= num1-num2;
        int multino=num1*num2;
        int dividno=num1/num2;

        System.out.println("ADD:" + num1 + "+" + num2 + "=" + sumno);
        System.out.println("SUB:" + num1 + "-" + num2 + "=" + subno);
        System.out.println("MULTI:" + num1 + "*" + num2 + "=" + multino);
        System.out.println("DIVI:" + num1 + "%" + num2 + "=" + dividno);
          
        sr.close();
    
    }
}