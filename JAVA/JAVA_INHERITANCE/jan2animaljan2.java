package JAVA_INHERITANCE;

public class jan2animaljan2 {
    void sound()
    {
        System.out.println("animal sound");
    }
}
class dog extends jan2animaljan2
{
     dog()
    {
        System.out.println("dog barks");
    }
}
class cat extends jan2animaljan2
{
    cat()
    {
        System.out.println("cat meows");
    }
}
class cow extends jan2animaljan2 
{
    cow()
    {
        System.out.println("cow moos");
    }
}
class getanimal{
public static void main(String [] args)
{
  
    dog d = new dog();
    d.sound();
    cat c = new cat();
    c.sound();
    cow w = new cow();
    w.sound();

}
}