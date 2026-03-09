package java_abstract;

abstract class Animal 
{
    abstract void eat();
    abstract void drink();
    abstract void sleep();
}

class dog extends Animal
{
    void eat()
    {
        System.out.println("dog eats");
        
    }
    void drink()
    {
        System.out.println("dog drinks");
    }
    void sleep()
    {
        System.out.println("dog sleeps");
    }
 }

 class cat extends Animal
 {
    public void eat()
    {
        System.out.println("cat eats");
    }
    public void drink()
    {
        System.out.println("cat drinks");
    }
    public void sleep()
    {
        System.out.println("cat sleeps");
    }
 }

 class goat extends cat
 {
    public void eat()
    {
         System.out.println("goat eats");
         super.eat();
    }
      public void drink()
    {
        System.out.println("goat drinks");
        super.drink();
    }
    public void sleep()
    {
        System.out.println("goat sleeps");
        super.sleep();
    }
 }
 
class maine
{
        public static void main(String[] args) {
        goat obj = new goat();
        obj.eat();
        obj.drink();
        obj.sleep();
    }
}