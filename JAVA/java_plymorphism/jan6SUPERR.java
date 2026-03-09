package java_plymorphism;
class gun
{
    public void fire()
    {
        System.out.println("fires");
    }
}
class LMG extends gun
{ 
    public void fire()
    {
        System.out.println("long machine gun");
        
    }
}
class SMG extends LMG
{
    public void fire()
    {
        System.out.println("short machine gun");
        super.fire();
    }
    
}
class maingun
{
    public static void main(String[] args) {
        SMG obj = new SMG();
        obj.fire();
    }
}