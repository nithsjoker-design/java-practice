package task_SASI;

 class Calculator
{
double a;
double b;
int c;
public int add(int a, int b)
{
    return a+b;
}
public double add( double a, double b)
{
    return a+b;
}
public int add(int a, int b, int c)
{
    return a+b+c;
}
public static void main(String[] args)
 {
    Calculator ni = new Calculator();
    System.out.println("add of a and b: "+ni.add(5,5));
    System.out.println("add of double a and b: "+ni.add(5.2, 5.3));
    System.out.println("add of a, b and c: "+ni.add(2,3,2));
}
}