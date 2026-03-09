package JAVA_INHERITANCE;

public class jan2paranetclass 
{
    void parent()
    {
        System.out.println("I gave my bike to my sons");
    }  
}
class son1 extends jan2paranetclass
{
    son1()
    {
        System.out.println("thanks to dad");
    }
}
class son2 extends son1
{
    son2()
    {
        System.out.println("thanks to brother");
    }
}
class shopkeeper extends son2
{
    shopkeeper()
    {
        System.out.println("thanks to son2");
    }
}

class neww{
    public static void main(String[] args) {
        son1 s = new son1();
        s.parent();
        son2 f = new son2();
        s.parent();
        shopkeeper sk = new shopkeeper();
        s.parent();
        
    }
}