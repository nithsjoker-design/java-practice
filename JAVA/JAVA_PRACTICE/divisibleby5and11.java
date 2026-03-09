import java.util.Scanner;

public class divisibleby5and11 {
    public static void main(String[] args)
    {
        Scanner ui = new Scanner (System.in);
        int ux = ui.nextInt();
                 if(ux %4==0 && ux %2==0)
                 {
                  System.out.println("it's divisible by 4 and an even number");
                 }
                 else if(ux %5==0 && ux %2!=0)
                 {
                    System.out.println("its divisible by 5 and an odd number");
                 }
                 else
                 {
                    System.out.println("invalid number!!!");
                 }

    }
}
