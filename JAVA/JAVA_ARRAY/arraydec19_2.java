package JAVA_ARRAY;

public class arraydec19_2 
{
    public static void main(String[] args) {
        int [] numbers ={1,2,3,4,5};
        int addi =0;
        for(int i=0;i<numbers.length; i++)
        {
            addi += numbers[i];
        }
        System.out.println("the sum of all numbers are: "+addi);
    }  
}
