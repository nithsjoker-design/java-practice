package JAVA_ARRAY;

public class arraylardec19 {
    public static void main(String[] args) {
        double arrayy[] ={20.44, 888, 99, 0};
        double largest = arrayy[0];
        for(double arraive:arrayy)
        {
            if(largest<arraive)
                largest = arraive;


        }
            System.out.print("the largest value is:" + largest);

     }
    
}
