package JAVA_INHERITANCE;

public class jan3single {
    int x=5;
    int y=3;
    int z=8;
    int h;
    int j;
}
class mine extends jan3single {
    public static void main(String[] args) {

jan3single obj = new jan3single();

int h=obj.x+obj.y;
int j=obj.x*obj.z;
int g=obj.z-obj.y;
System.out.println("addition :"+h);
System.out.println("multiply :"+j);
System.out.println("subtract :"+g);
}
}