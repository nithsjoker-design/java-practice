package java_plymorphism;

class Vehicle {
    public void fuel()
    {
        System.out.println("---Different kind of fuel used based on vehicle type---");
        
    }
}
    class Car extends Vehicle
    {  
        public void fuel()
        {
            System.out.println("   car uses diesel!!");
        }
    }
    class Bike extends Vehicle
    {
        public void fuel()
        {
            System.out.println("   bike uses petrol!!");
        }
    }
    class EVcar extends Vehicle
    { 
        public void fuel()
        {
            System.out.println("   ev car uses electric charge!! ");
        }
    }

public class jan6poly{
    public static void main(String[] args) {
        Vehicle vh = new Vehicle();
        Bike mybike = new Bike();
        Car mycar = new Car();
        EVcar myEV = new EVcar();
        vh.fuel();
        mybike.fuel();
        mycar.fuel();
        myEV.fuel();
    }
}   
