package task_SASI;

 class Employee 
    {
        String name="Nithish";
        static double salary=8000.34;
    }
    class Manager extends Employee
    { 
        public double displaytotalsalary()
        {
        double bonus=2000;
        double totalSalary = salary+bonus;
        return totalSalary;
        }
    }
class Taskmain 
{
    public static void main(String[] args) {
        Manager obj = new Manager();
        double total=obj.displaytotalsalary();
       System.out.println("Total salary: " + total);
    }
}
