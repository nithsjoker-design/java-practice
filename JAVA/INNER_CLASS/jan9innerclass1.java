package INNER_CLASS;

class outer 
{
    int var = 10;
    class inner
    {
        void display()
        {
            System.out.println("My name is XXX");
            System.out.println("My rank is " + var);
        }
    }
}
class hive
{
    public static void main(String[] args) 
    {
        outer obj = new outer();
        outer.inner obj1 = obj.new inner();
        obj1.display();
    }
}