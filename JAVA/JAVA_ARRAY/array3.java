package JAVA_ARRAY;

public class array3 {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;
         for (int num: numbers) 
            {
             System.out.println(num);
            }
         String[] fruits= {"apple", "goa","grapes", "banana"};
         
         System.out.println("the placement of fruit in :" + fruits[1]);
         System.out.println("the placement of numbers in:" + numbers[1]);
    }
    
}
