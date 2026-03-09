import java.util.Scanner;

public class largestnumber
{
    public static void main(String[] main)
    {
        Scanner hi = new Scanner(System.in);
       
        int num1= hi.nextInt();
        int num2 = hi.nextInt();
        int num3 = hi.nextInt();

        if(num1<num2)
        {
            if(num2<num3)
            {
                System.out.println("The largest number is num 3" + num3);
            }
            else
            {
                System.out.println("The largest number is num 2 "+ num2);
            }
        }
        else 
        {
            System.out.println("The largest number is num 1" + num1);
        }
        
    }

}

    