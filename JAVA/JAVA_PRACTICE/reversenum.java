import java.util.Scanner;

public class reversenum
{
    public static void main(String[] args)
    {
    
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number to reverse:");
        String sampleString = sc.nextLine();
        String reveString = "";
        for (int i=0; i<sampleString.length(); i++ )
        {
            reveString = reveString+ sampleString.charAt(i);
        }
        

        
        System.out.print(reveString);
        sc.close();

    }
}