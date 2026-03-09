package JAVA_INHERITANCE;
class Bike {
    void move()
    {
        System.out.println("can reach upto 120kmph!");
    }
}
    interface Capacity
    {
        void mileage();
    }
    interface Abs
    {
        void goldAbs();
    }
class Ktm extends Bike implements Capacity, Abs
{
    
    @Override
    public void mileage() 
    {
      System.out.println(" ~mileage of 35 kms!");  
    }
    @Override
    public void goldAbs()
    {
        System.out.println(" ~used golden folks!");
    }
    void buy()
    {
        System.out.println("Features of the bike: ");
        move();
        mileage();
        goldAbs();
    }
}
    public class jan5methodoverridinghybrid{
    public static void main(String [] args)
    {
        Ktm obj = new Ktm();
        obj.buy();
    }
}
