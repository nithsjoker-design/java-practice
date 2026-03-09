package JAVA_ARRAY;

public class arrayforeachoddorevendec19 {
    public static void main(String[] args) {
        int [] values ={1,2,3,4,5,6,7};
        int oddnumber =0 ;
        int evennumber =0;
        for(int num : values)
        {
            if(num %2==0)
            {
                evennumber++;
            }
            else
            {
                oddnumber++;
            }
        }
        System.out.println("the array is:"+values);
         System.out.println("the entered value is odd:"+oddnumber);
         System.out.println("the entered value is even:"+evennumber);
    } 
}
