package JAVA_INHERITANCE;
interface visi{
int x=2;
int y=1;
int z=x+y;
}
 class sum implements visi{
    int b=9;
    int m=b+z;
}
class sub implements visi{
    int h=1;
    int l=z-h;
}
public class jan5interface
{
    public static void main(String[] args) {
        sum obj = new sum();
        sub obj1 = new sub();
        System.out.println("addition: "+obj.m);
        System.out.println("subtraction: "+obj1.l);
    }
} 