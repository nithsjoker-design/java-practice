package ENUM.ENUM_CONSTRUCTOR;

enum level{
    LOW("low level"),
    MID("mid level"),
    HIGH("high level");

    private String var;
private level(String var)
{
    this.var = var;
}
public String getVar()
{
    return var;
}
public class mainnenum
{
    public static void main(String[] args)
    {
        level tvar = level.LOW;
        System.out.println(tvar.getVar());
    }
}
}