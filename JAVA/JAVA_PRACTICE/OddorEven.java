import java.util.Scanner;

public class OddorEven {
    public static void main(String[] args) {
        Scanner hi = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = hi.nextInt();
        
        if (num % 2 == 0) 
        {
            System.out.println("The given number is EVEN");
        }
         else if (num % 1==0) {
            System.out.println("The given number is ODD");

         }
         else
             {
            System.out.println("Unidentified input!!!");
             }
        
        hi.close();
    }
}
