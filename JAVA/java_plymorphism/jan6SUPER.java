package java_plymorphism;

 class Animal 
{
    public void eat()
    {
        System.out.println("animal eats");
    }
}

class Cat extends Animal
{
    public void eat()
    {
        System.out.println("cat eats");
        
    }
}
class elephant extends Animal{
    public void eat()
    {
        System.out.println("elep eats");
        super.eat();
    }
}
class classso
{
public static void main(String [] args)
{
    elephant obj = new elephant();
    obj.eat();
}
}
