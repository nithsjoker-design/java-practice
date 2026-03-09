package JAVA.JAVA_RECURSION;

public class dec29recursionsquareofnumbers {
    public static int squarte(int n)
    {
        if(n==0)
        {
        return n;
        }
        System.out.println(" square of this number is " +n+ " " +(n*n));
        return squarte(n-1);
        
    }
    public static void main(String [] args)
    {
     squarte(10);
    }
}
