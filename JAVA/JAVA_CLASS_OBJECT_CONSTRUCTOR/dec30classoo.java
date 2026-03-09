package JAVA_CLASS_OBJECT_CONSTRUCTOR;

public class dec30classoo {
    int x,y,z,c;
    public dec30classoo()
    {
        x=8;y=9;z=1;
       c= x*y*z;
    }
    public static void main(String[] args)
    {
    dec30classoo objo = new dec30classoo();
    System.out.println(objo.c);
}
}
