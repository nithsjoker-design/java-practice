package JAVA_INHERITANCE;
class GangBWEmpire {
    void gun()
    {
        System.out.println("gang has the guns!!!");
    }
}
interface Thompsons
{
    void thompsons();
}   
interface LMGs
{
    void lmgs();
}
interface Marksman
{
    void marksman();
}
class GangRitz extends GangBWEmpire implements Thompsons, LMGs, Marksman
{
    @Override
    public void thompsons()
    {
        System.out.println("thompsons are from the Germans!!");
    }
    @Override
    public void lmgs()
    {
        System.out.println("lmgs are from the russians!!");
    }
    @Override
    public void marksman()
    {
        System.out.println("marksman are from new jersey!!");
    }
    void lordo()
    {
        System.out.println("__OUR___RIVALRY__");
        gun();
        thompsons();
        lmgs();
        marksman();
    }
}
public class jan5methodoverridinghybrid2
{
    public static void main(String[] args) {
        
    GangRitz obj = new GangRitz();
    obj.lordo();
    }
}