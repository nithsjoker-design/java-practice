import java.util.Scanner;

public class NegativePositiveZero {
    public static void main(String[] args)
    {
        Scanner tim = new Scanner(System.in);
        int lol = tim.nextInt();

        if(lol<1)
        {
            System.out.println("the integer is zero"+ lol);
        }
        else if(lol<0)
        {
            System.out.print("the integer is negative"+lol);
        }
        else
        {
            System.out.println("the integer is positive"+lol);
        }  
        System.out.println(lol);
    }   
}
