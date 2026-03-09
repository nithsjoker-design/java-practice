package INTERFACE;

interface Animal {
    public void eat();
}
interface WildAnimal{
    public void killeat();
}
class cat implements WildAnimal,Animal{
      public void eat()
    {
        System.out.println("cat eats veg");
    }
    public void killeat()
    {
        System.out.println("cat aslo eats non-veg");
    }
}
class mainMultiple
{
    public static void main(String [] args)
    {
        cat obj = new cat();
        obj.eat();
        obj.killeat();
    }
}