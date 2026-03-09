package JAVA_CLASS_OBJECT_CONSTRUCTOR;  //this //THIS

public class dec31parameterizedconstructor {
    String brand;
    int series;
    String model;
    int mileage;
  public dec31parameterizedconstructor(String brand, int series)
 {
    this.brand= brand;
    this.series = series;
 }
 public dec31parameterizedconstructor(String brand, int series, String model)
 {
    this.brand = "";
    this.series = 0;
    this.model = model;
    
 }
 public dec31parameterizedconstructor(String brand, int series, String model, int mileage)
 {
    this.brand = "";
    this.series = 0;
    this.model = "";
    this.mileage = 0;
 }
 public void display()
 {
    System.out.println("brand-"+" "+brand+" series-" +series);
 }
  public void display1()
 {
    System.out.println("brand-"+" "+brand+" series-"+series+" model-"+ model);
 }
  public void display2()
 {
    System.out.println("brand-"+" "+brand+" series-"+series+" model-"+ model+ " mileage "+ mileage);
 }
public static void main(String[] args) {
    dec31parameterizedconstructor obj = new dec31parameterizedconstructor("KTM",125);
    System.out.println("two parameterized constructor ");
    obj.display();
    System.out.println("************");

    dec31parameterizedconstructor obj1 = new dec31parameterizedconstructor("KTM",200, "RC");
    System.out.println("three parameterized constructor ");
    obj1.display1();
    System.out.println("************");

    dec31parameterizedconstructor obj2 = new dec31parameterizedconstructor("KTM",390, "DUKE", 18);
    System.out.println("four parameterized constructor ");
    obj1.display2();
    System.out.println("************");

}
}


