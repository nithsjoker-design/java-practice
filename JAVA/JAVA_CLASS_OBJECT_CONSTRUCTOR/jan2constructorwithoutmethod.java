package JAVA_CLASS_OBJECT_CONSTRUCTOR;

public class jan2constructorwithoutmethod {
    int x,y,z,v;
    jan2constructorwithoutmethod()
    {
     x=1;y=2;z=6;
     v=x*y*z;
    }
    public static void main(String[] args)
    {
        jan2constructorwithoutmethod obj = new jan2constructorwithoutmethod();
        System.out.println(obj.v);
    }
}
