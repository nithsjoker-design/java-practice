

public class calculatordec24 {
    public static int addvalue(int a, int b)
    {
        int sum = a+b;
        return sum;
     }
    public static int subValue(int a, int b)
    {      
          int sub =a-b;
          return sub;
    }
    public static int mulvalue(int a, int b)
    {
        int  mul = a*b;
        return mul;
    }
    public static int divvalue(int a,int b)
    {
        int div= a/b;
        return div;
    }
    public static int modvalue(int a, int b)
    {
        int mod = a%b;
        return mod;
    }
        public static void main(String[] args) {
            int result = calculatordec24.addvalue(1,2);
            System.out.println("addition: "+result);
           
            int result1 = calculatordec24.subValue(1,2);
            System.out.println("subtraction: "+result1);

            int result2 = calculatordec24.mulvalue(3,4);
            System.out.println("Multiplication: " + result2);

            int result3 = calculatordec24.divvalue(4,2);
            System.out.println("Division: "+ result3);

            int result4 = calculatordec24.modvalue(2,8);
            System.out.println("Modolus: "+result4);
        }
    }

    
  
