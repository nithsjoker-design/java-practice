package java__encapsulation;

class Person
{
    private String name;
    private int age;

    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name= name;
    }
    public int getAge()
    {
        return age;
    }
    public void setAge(int age)
    {
        if(age>0 && age<80)
        {
            this.age=age;
        }
        else{
            System.out.println("invalid age!!!");
        }
    }
public static void main(String[]args)
{
    Person pp= new Person();
    pp.setName("nithish");
    pp.setAge(21);
    pp.setAge(100);
    System.out.println("my name is: "+pp.getName());
    System.out.println("my age is: "+pp.getAge());
}
}