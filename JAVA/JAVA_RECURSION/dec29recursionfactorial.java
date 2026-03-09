package JAVA_RECURSION;
public class dec29recursionfactorial {
    public static int factorial(int n)
    {
        if(n>1)
        {
            return n * factorial(n-1);
        }
        else{
            return 1;
        }
    } 
    public static void main(String [] args)
    {
        System.out.println("Factorial of : "+ factorial(3));
       
    }
    
}
