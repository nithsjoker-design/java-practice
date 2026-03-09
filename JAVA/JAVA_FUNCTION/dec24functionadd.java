

import java.lang.reflect.Constructor;

public class dec24functionadd {
    public int testValue(int a,int b)
    {
        int sum = a+b;
        return sum;
    }
    public static void main(String[] args) {
        
        dec24functionadd jo = new dec24functionadd();

        int result = jo.testValue(5,6) ; 
        System.out.println("Additon:"+result);
    }
    
}
