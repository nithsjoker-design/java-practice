package INNER_CLASS;

 class nova1 {
    String a="bin";
    int x=4;
    class nova2
    {
        String b="Go";
        int y=9;
    }
}
class mainn{
public static void main(String[] main)
{
    nova1 obj = new nova1();
    nova1.nova2 obj1 = obj.new nova2();
    System.out.println(obj.x+obj1.y);
    System.out.println(obj.a+obj1.b);
}
}