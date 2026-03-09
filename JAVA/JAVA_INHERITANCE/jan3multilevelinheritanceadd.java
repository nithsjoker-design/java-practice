package JAVA_INHERITANCE;

public class jan3multilevelinheritanceadd {
    int i=8;
}
class clas extends jan3multilevelinheritanceadd
{
    int j=6;
}
class apollo extends clas
{
    int k=9;
}
class merge extends apollo
{
    int l=5;
    void display()
    {
        int sum =i+j+k+l;
        System.out.println("sum of all numbers: "+sum);
    }
}
 class maind{
    public static void main(String[] args) 
    {
      merge objj= new merge();
      objj.display();
    }
}