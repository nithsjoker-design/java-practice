import java.util.Scanner;


public class allmath
{
    @SuppressWarnings("resource")
    public static void main(String[] args)
    {
        Scanner ux = new Scanner(System.in);
        System.out.println("ENTER THE FUCTION TO BE PERFORMED: ");
        
        String nova = ux.nextLine();
       
       switch(nova)
       {
        case "add": 
       
        Scanner sr = new Scanner(System.in); 
        
        System.out.println("Enter value for a: ");
        int num1=sr.nextInt();
        System.out.println("Enter value for b:");
        int num2=sr.nextInt();
        int sumno= num1+ num2;
        System.out.println("ADD:" + num1 + "+" + num2 + "=" + sumno);
       
        break;

        case "subtract":

        Scanner gr = new Scanner(System.in); 

        System.out.println("Enter value for c: ");
        int num3=gr.nextInt();
        System.out.println("Enter value for d:");
        int num4=gr.nextInt();
        int subno= num3-num4;
        System.out.println("SUB:" + num3 + "-" + num4 + "=" + subno);

       break;

       case "multiply":

       Scanner yr = new Scanner(System.in); 

        System.out.println("Enter value for e: ");
        int num5=yr.nextInt();
        System.out.println("Enter value for f:");
        int num6=yr.nextInt();
        int multino= num5*num6;
        System.out.println("SUB:" + num5 + "*" + num6 + "=" + multino);

        break;

        case "divide":

        Scanner xr = new Scanner(System.in); 

        System.out.println("Enter value for g: ");
        int num7=xr.nextInt();
        System.out.println("Enter value for h:");
        int num8=xr.nextInt();
        int dividno= num7/num8;
        System.out.println("DIVI:" + num7 + "%" + num8 + "=" + dividno);
        
        break;
       

        default:
            System.out.println("METHOD NOT FOUND!!!");

       }


    }
}