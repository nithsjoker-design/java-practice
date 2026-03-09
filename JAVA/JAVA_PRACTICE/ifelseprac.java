import java.util.Scanner;

public class ifelseprac {
    
    public static void main(String[] args)
    {
    @SuppressWarnings("resource")
    Scanner ij =new Scanner(System.in);
    System.out.print("Enter an value(Integer):");
    int i = ij.nextInt();
    

    if(i % 2 != 0)
    {
        System.out.print("Weird");
    }
    else if(i%2 == 0 && (i>=2 && i<=5))
    {
        System.out.println("not weird");
    }
    else if(i%2 == 0 && (i>=6 && i<=20))
    {
        System.out.print("Above 6 weird");
    }
    else if(i%2 == 0 &&(i>20))
    {
        System.out.println("above 20 not weird");
    }
    }                                
    
}
