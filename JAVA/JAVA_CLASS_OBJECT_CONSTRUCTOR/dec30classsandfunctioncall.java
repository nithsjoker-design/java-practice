package JAVA_CLASS_OBJECT_CONSTRUCTOR;

public class dec30classsandfunctioncall {
    int x,y,z,c;

public dec30classsandfunctioncall()
{
  x=5;y=6;z=9;
  c=x+y-z;
}                                                    
public void display()
{
  System.out.println("the output " + c);
}
public static void main(String [] args)
{
    dec30classsandfunctioncall objo = new dec30classsandfunctioncall();
    
    objo.display();
}

}