package JAVA_INHERITANCE;

public class jan3multilevel {
    int x=2;
    int y=3;
    
}
class minee extends jan3multilevel
{   
    minee obj4 = new minee();
    int s=x+y;
    int h=1;
    void display()
    {
    System.out.print("addition 1:"+s);
    }
}
class none extends minee
{
    int l=1;
    public static void main(String[] args) {
        none obj3 = new none();
        System.out.println("addition 2:"+(obj3.l+obj3.h+obj3.s));
        obj3.display();
        }
}

