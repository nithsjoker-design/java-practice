import java.util.Scanner;

public class lowerCaseUpper
{
    public static void main(String[] args) 
    {

    Scanner hi = new Scanner(System.in);
    String chr = hi.next();

    if(chr != chr.toUpperCase())
    {
        System.out.println("its a lower case");
    }
    else
    {
        System.out.println("its a upper case");
    }
}
}