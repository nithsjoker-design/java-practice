package task_SASI;

class Employee
{
    static String name="Nithish";
    static double salary=8000;
}
class Manager extends Employee
{
     static void display4()
    {
    double bonus= 2000;
    double totalSalary = salary+bonus;
    System.out.println("total salary: "+totalSalary+" "+"Name: "+ name);
    }
}
class mainsalary
{
    public static void main(String[] args) {
        Manager.display4();  
    }
}