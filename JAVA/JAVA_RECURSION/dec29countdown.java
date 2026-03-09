package JAVA_RECURSION;
public class dec29countdown {
    static void countdown(int n)
    {
        if(n>0)
        {
        countdown(n-1);
        System.out.println(n +" ");
        }
    }
    public static void main(String [] args)
    {
        countdown(5);
    }
}
