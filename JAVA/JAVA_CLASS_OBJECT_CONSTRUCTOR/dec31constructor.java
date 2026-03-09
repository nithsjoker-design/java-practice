package JAVA_CLASS_OBJECT_CONSTRUCTOR;
import java.util.Scanner;

public class dec31constructor {
    int v,n,m,p,k,l;
    static int num,num1,num2;

    public void display()
    {
        System.out.println("the output for addition is : "+ num);
        
    }
    public void display1()
    {
        System.out.println("the output for subtraction is: "+ num1);
    }
    public void display2()
    {
        System.out.println("the output for multiplication is: "+ num2);
    }
public static void main(String[] args)
    {
        dec31constructor obj = new dec31constructor();
        Scanner fe = new Scanner(System.in);
        System.out.println("Give values for 'v' and 'n' to add: ");
       
        int v= fe.nextInt();
        int n = fe.nextInt();

        System.out.println("Give values for 'm' and 'p' to sub: ");
        int m= fe.nextInt();
        int p = fe.nextInt();

        System.out.println("Give values for 'k' and 'l' to sub: ");
        int k= fe.nextInt();
        int l= fe.nextInt();

        num=v+n;
        num1=m-p;
        num2=k*l;
        
        obj.display();
        obj.display1();
        obj.display2();
    }
}