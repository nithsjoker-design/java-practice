package task_SASI;


class Vehicle
{
    public void speed()
    {
        System.out.println("speed varies based on vehicle type");
    }
}
class bike extends Vehicle 
{
    public void speed()
    {
        System.out.println("bike speed is less than car");
    }
}
class car extends Vehicle
{
    public void speed()
    {
        System.out.println("car is faster than bike");
    }
}
class mainnnn111
{
    public static void main(String[] args) 
    {
            car obj =new car();
            bike obj1= new bike();
            obj1.speed();
            obj.speed();

    }
}