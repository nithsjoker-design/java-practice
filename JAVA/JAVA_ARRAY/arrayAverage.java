package JAVA_ARRAY;

public class arrayAverage
{
    public static void main(String[] args) {
   
    double arrayy[] ={71.2,44,5.55,784.0,89, 0.7};
    double sum =0.0;
    for(double inv:arrayy)
    {
        sum+=inv;
    }
    double average = sum/arrayy.length;
    System.out.println("the average of all double values are:" +average);

}
 }