package JAVA_INHERITANCE;

    interface calc{
        int x=1;
        int y=3;
    }
    class firstoo implements calc 
    {
        int z=x+y;
    }
    class subA extends firstoo
    {
        int a=2;
        int w=z+a;
    }
    class subB extends firstoo
    {
        int e=3;
        int r=z-e;
    }
    class subA1 extends subA
    {
        int t=2;
        int u=w*t;
    }
    class subB1 extends subB
    {
        int i=2;
        int p=i*r-e;
    }
    public class jan5hybridinterface
    {
        public static void main(String [] args)
        {
            subA1 obj = new subA1();
            subB1 obj1 = new subB1();
            System.out.println("the output of first---subA---subA1 : "+obj.u);
            System.out.println("the output of first---subB---subB1 : "+obj1.p);
        }
    }
    
