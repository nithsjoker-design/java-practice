import java.util.Scanner;

//   dec26 odd or even 
public class dec26oddorevenboolean {
    public static Boolean num(int numbers)
    {
        return numbers %2==0;
        
    }
    public static void main(String[] args) {
        System.out.println(num(8));
        System.out.println(num(7));
    }
}