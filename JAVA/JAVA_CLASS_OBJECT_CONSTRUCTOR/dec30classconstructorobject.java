package JAVA_CLASS_OBJECT_CONSTRUCTOR;

 class dec30classconstructorobject {
    int x,c,y,z,d;
    public dec30classconstructorobject()
    {
     x=2;y=7;z=8;
     c=x+y+z;
    //  d=x-y-z;
    }
    public int display()
    {
        System.out.print("the output");
        return c;

    }
    // public int display1()
    // {
    //     System.out.println("fuwgy");
    //     return d;
    // }
    public static void main(String[] args)
    {
        dec30classconstructorobject obje = new dec30classconstructorobject();
        System.out.println(obje.display());
    }
}                  
