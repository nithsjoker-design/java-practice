package JAVA_INHERITANCE;

public class jan3hierarchical {
int x=9;
int h=3;
int i=2;
}
class nova extends jan3hierarchical{
    public static void main(String[] args) {
        jan3hierarchical obj = new jan3hierarchical();

        int y=7;
        int z=obj.x+y;
        int t=obj.x*y;
        int k=obj.h+obj.i;
        int d=obj.x-y;
    
        System.out.println("Addition 1: "+z+ " addition 2: "+k);
        System.out.println("multiplication: " +t);
        System.out.println("subtract: "+d);   
    }
}
class nova1 extends jan3hierarchical{ 
    public static void main(String[] args) {
    jan3hierarchical q = new jan3hierarchical();
    int u= q.x+q.h;
    System.out.println("result : "+ u);
    }
}        