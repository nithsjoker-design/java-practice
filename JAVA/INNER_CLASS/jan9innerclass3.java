package INNER_CLASS;

class outer12 {
    public void immutableDisplay()
    {
    final String message ="hello";
    class inner12
    {
        void accessImmutabledisplay()
        {
            System.out.println(message);
        }
    }
    inner12 obj = new inner12();
    obj.accessImmutabledisplay();
}
public static void main(String[]args)
{
    outer12 obj1 = new outer12();
    obj1.immutableDisplay();
}
}