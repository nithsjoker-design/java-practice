package java_abstract;

 abstract class VehicleSpecs {
    abstract void brandName();
    abstract void brandSeries();
    abstract void brandMileage();
    abstract void brandHP();
}
class KTM extends VehicleSpecs 
{
    public void brandName()
    {
        System.out.println("DUKE");
    }
    public void brandSeries()
    {
        System.out.println("series 200");
    }
    public void brandMileage()
    {
        System.out.println("mileage 35");
    }
    public void brandHP()
    {
        System.out.println("hourse power 24");
    }
}
class vehiclemain
{
    public static void main(String[] args)
    {
        KTM obj = new KTM();
          obj.brandName();
          obj.brandSeries();
          obj.brandMileage();
          obj.brandHP();
    }
}

