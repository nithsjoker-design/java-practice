package java_plymorphism;

class Superr {
    public void display()
    {
        System.out.println("super is a keyword");
    }
}
class superkw extends Superr{
    public void display()
    {
        System.out.println("super is not a keyword!");
        
    }
}
class koo extends Superr
{
    public void display()
    {
        System.out.println("super isnt allowed");
        super.display();
    }

}
class majorr
{
    public static void main(String[] args) {
        koo obj = new koo();
        obj.display();
    }
}
