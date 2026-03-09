package JAVA_INHERITANCE;

public class jan3singleinheri
{
    int j=9; int k=7; int y=3;
    int sum=j+k+y;
}
class no1 extends jan3singleinheri
{
    int j=7; int k=6; int y=6;
    int sum1= j+k+y;
    int mul= sum1+sum;
}
class no2 extends no1
{ 
    public static void main(String[] args) {
        no1 rr = new no1();
        System.out.println("sum of two classes are: "+rr.mul);
    }
} 