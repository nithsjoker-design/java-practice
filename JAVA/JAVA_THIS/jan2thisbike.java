package JAVA.JAVA_THIS;

public class jan2thisbike {
    String brand = "KTM";
    String model ="duke";
    int series;
    int mileage;
     jan2thisbike(String brand)
    {
        brand=brand;
    }

    jan2thisbike(String brand,String model)
    {
        this.model=model;
        this.brand=brand;
    }
     jan2thisbike(String brand,String model,int series)
    {
    
        this.model=model;
        this.series=series;
    }
    jan2thisbike(String brand,String model,int series, int mileage)
    {
        brand=brand;
        this.model=model;
        this.series=series;
        this.mileage=mileage; 
    }
    public void display1()
    {
       System.out.print("bike brand : "+brand +" || " + " bike model : "+ model+ " || "+ "bike series : "+ series+ " || " +"bike mileage : "+ mileage);
    }
    public static void main(String [] args)
    {
     jan2thisbike objo = new jan2thisbike("yamaha","rc",155);
     objo.display1();
    

    }
}
