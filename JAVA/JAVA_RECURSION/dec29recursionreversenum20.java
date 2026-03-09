package JAVA.JAVA_RECURSION;

public class dec29recursionreversenum20 {
    public static int reversenum(int n)
    {
        if(n==0)
        {
            return n;
        }
        System.out.println(n);
        return reversenum(n-1);
    }
    public static void main(String [] args)
    {
        reversenum(20);
    }
}
