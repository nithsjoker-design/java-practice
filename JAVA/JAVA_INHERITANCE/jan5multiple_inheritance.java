package JAVA_INHERITANCE;

interface Eat
{
    void eat();
}
interface Bark
{
    void bark();
}
class Dog implements Eat, Bark
{
   public void eat()
   {
        System.out.println("dog is eating");
   }
   public void bark()
   {
    System.out.println("dog is barking");
   } 
  
}
public class jan5multiple_inheritance
{
    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.eat();
        obj.bark();
    }
}
