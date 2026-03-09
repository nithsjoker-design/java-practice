package JAVA_INHERITANCE;



class Vehicle
{
    void move()
    {
        System.out.println(" ~vehicle can reach 100kmph");
    }
}
    interface Gps
    { 
       void navigate();
    }
    interface Musicplayer
    {
        void playmusic();
    }

    class Electriccar extends Vehicle implements Gps, Musicplayer{
    @Override
    public void navigate()
    {
        System.out.println(" ~accurates routes");
    }
    @Override
    public void playmusic()
    {
        System.out.println(" ~plays music");
    }
 void drive()
 {
    System.out.println("Features of the electric car"); 
    move();
    navigate();
    playmusic();
 }
}
public class jan5methodoverriding{
 public static void main(String [] args)
 {
    Electriccar obj = new Electriccar();
    obj.drive();
 }
}