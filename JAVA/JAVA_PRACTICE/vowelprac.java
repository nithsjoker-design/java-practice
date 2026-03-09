import java.util.Scanner;

public class vowelprac {

    public static void main(String[] args)
    {
        Scanner np = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = np.next().charAt(0);
        System.out.println(ch);
        if(ch == 'a'|| ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
        {
           System.out.println("this is a vowel");
        }

    }

    
}
