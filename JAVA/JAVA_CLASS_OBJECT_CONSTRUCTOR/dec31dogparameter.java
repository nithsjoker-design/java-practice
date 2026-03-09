package JAVA_CLASS_OBJECT_CONSTRUCTOR;

public class dec31dogparameter {
    String name="test";
    int age;
    double tag;

    public dec31dogparameter(String name,int age)  {
    
        System.out.println("name----->>>");
        System.out.println(this.name);
        System.out.println(tag);
    }

    public dec31dogparameter(String name,int age, double tag){
        this.name = name;
        this.age =age;
        this.tag =tag;
    }
  
    public void display(){
        System.out.println("pet's name - "+name);
        System.out.println("pet's age - "+age);
    }
    public void display1()
    {
        System.out.println("pet's name - "+name);
        System.out.println("pet's age - "+age);
        System.out.println("pet's dog_tag - "+tag);
    }
    public static void main(String [] args){
        System.out.println("CAT 1");
        dec31dogparameter  cat = new dec31dogparameter("KITTY",3);
        cat.display();
        System.out.println();

        System.out.println("CAT 2");
        dec31dogparameter anothercat  = new dec31dogparameter("MEOW",5);
        anothercat.display();
        

        System.out.println();
        System.out.println("||||||||||");
        System.out.println();

        System.out.println("DOG 1");
        dec31dogparameter dog = new dec31dogparameter("JIMMY", 4,8.7);
        dog.display1();
        System.out.println();

        System.out.println("DOG 2");
        dec31dogparameter anotherdog= new dec31dogparameter("REMMY", 3,7.1);
        anotherdog.display1();
        System.out.println();


    }
}
    