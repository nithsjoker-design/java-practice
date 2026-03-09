package task_SASI;
class Employee1
{
    String name="Nithish";
    static double salary=8000.35;
}
class Manager1 extends Employee1
{
     static void display4()
    {
    double bonus= 2000;
    double totalSalary = salary+bonus;
    System.out.println("total salary: "+totalSalary);
    }
}
class mainsalary1
{
    public static void main(String[] args) {
     Manager1.display4(); 
    }
}
