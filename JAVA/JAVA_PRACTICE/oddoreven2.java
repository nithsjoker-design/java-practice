import java.util.Scanner;

public class oddoreven2 {
    public static void main(String [] args)
    {
        Scanner nef = new Scanner(System.in)
        
            int remote = nef.nextInt();
            if(remote  % 2 == 0)
            {
             System.out.println("Entered number is even");
            }
            else
            {
                System.out.println("Entered number is odd");
            }
            nef.close();
        
    }
    
}
