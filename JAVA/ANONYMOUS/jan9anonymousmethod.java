package ANONYMOUS;

class Animalo {
    void eat()
    {
        System.out.println("eats");
    }
    void sound()
    {
        System.out.println("sounds");
    }
    void sleep()
    {
        System.out.println("sleeps");
    }
}
class mainAnimalo
{
    public static void main(String[] args)
    {
        Animalo obj = new Animalo() {
            public void eat()
            {
                System.out.println("animal eats");
            }
            public void sound()
            {
                System.out.println("animal sounds");
            }
            public void sleep()
            {
                System.out.println("animal sleeps");
            }
        };
        obj.eat();
        obj.sound();
        obj.sleep();
    }
}
