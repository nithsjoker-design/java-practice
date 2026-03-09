
 class outer
 { 
    int strength =25;
    void display()
    {
        System.out.println("class A");
        System.out.println("we are outer class students! - "+strength);
        
    }
    class inner
    {
        int strength =30;
        void display1()
        {
            System.out.println("class B");
            System.out.println("we are inner class students! - "+strength);
            
        }
    }
}
class main2
{
    public static void main(String[] args) {
        outer obj = new outer();
        outer.inner obj1 = obj.new inner();
        obj.display();
        obj1.display1();
        System.out.println("Total no. of students: "+(obj.strength+obj1.strength)); 

    }
}
