import java.util.Scanner;

class Palindromee
{
    public static void main(String[] args)
    {
        @SuppressWarnings("resource")
        Scanner ij = new Scanner(System.in);
        System.out.println("Enter a palindrome name:");
        @SuppressWarnings("unused")
        String highs = ij.nextLine();


        String hi = "madam";
        StringBuilder reversed = new StringBuilder(hi).reverse();

        if(hi.equals(reversed))
        {
            System.out.print("this is a palindrome");
        }
        else 
        {
            System.out.print("this is not a palindrome");
        }
    }
}