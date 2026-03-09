public class dec27twofunctionsaddnew {
    public static int add(int a,int b)
    {
        return a+b;
    }
    public static int add(int a, int b, int c)
    {
        return a+b+c;
    } 
    public static void main(String[] args) {
         demoo cal = new demoo();
        System.out.println(cal.add(2,3));
        System.out.println(cal.add(2,3,7));
}
}
