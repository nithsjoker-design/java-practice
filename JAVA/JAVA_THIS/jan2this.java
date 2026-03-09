package JAVA.JAVA_THIS;

public class jan2this {
    String name="siva"; 
    int age=8;
    double height =6.1;
jan2this(String name)
{
  this.name=name;
}
jan2this(String name, int age)
{
    this.name=name;
    this.age=age;
}
jan2this(String name, int age, double height )
{
    this.age=age;
    this.height=height;
}

public void display()
{
    System.out.println("my name is : "+ name + " ||"+ " age is: "+ age+ " ||"+"my height is : "+height);
}
public static void main(String [] args)
{
    jan2this obj = new jan2this("nithish",7, 5.8);
    obj.display();  
} 
}
