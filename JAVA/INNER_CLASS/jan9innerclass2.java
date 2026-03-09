package INNER_CLASS;



 class outer11
 { 
    int strength =25;
    void display()
    {
        System.out.println("class A");
        System.out.println("we are outer class students! - "+strength);
        
    }
    class inner11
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
        outer11 obj = new outer11();
        outer11.inner11 obj1 = obj.new inner11();
        obj.display();
        obj1.display1();
        System.out.println("Total no. of students: "+(obj.strength+obj1.strength)); 
    }
}
