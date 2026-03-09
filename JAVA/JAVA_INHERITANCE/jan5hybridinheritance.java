package JAVA_INHERITANCE;

class first {
    int x= 9;
    int y= 3;
    int z = x + y;
}
class qo extends first
{
    int a=4;
    int b=z+a;
}
class wo extends first
{
    int e=7;
    int m=z-e;
}
class eo extends qo
{
    int f=7;
    int j=f*b;
}
class uo extends wo
{
    int r= 11;
    int t=1;
    int p=r*t-m;
}
public class jan5hybridinheritance
{
    public static void main(String [] args)
    {
        uo obj = new uo();
        eo obj1 = new eo();
        System.out.println("the output 1 of hybrid inheritance is: " +obj1.j);
        System.out.println("the output 2 of hybrid inheritance is: " +obj.p);
    }
}