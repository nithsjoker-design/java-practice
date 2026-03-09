package java__encapsulation;

class Arithmetic {
private int a=2, b=3, c=4;
public int x=1,y=2,z=3;
public int q=x+y+z; 
private int w=a+b+c;
public static void main(String[]args)
{
    Arithmetic obj = new Arithmetic();
    System.out.println(obj.q);
    // System.out.println(obj.w);
}
}
