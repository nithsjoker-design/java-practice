package JAVA_INHERITANCE;

public class jan3multipleinheritance {
    int a=2;
    int b=9;
    int c=a+b; 
}
class clas1 extends jan3multipleinheritance
{
    int d=4;
    int e=c-d;
}
class clas2 extends clas1
{
    int f=7;
    int g=e*f;
} 
class mainn
{
    public static void main(String[] args) {
     clas2 obj = new clas2();
     System.out.println(obj.g);   
    }
}
