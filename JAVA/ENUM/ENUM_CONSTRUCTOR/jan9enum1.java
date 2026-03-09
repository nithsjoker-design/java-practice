package ENUM.ENUM_CONSTRUCTOR;

 class enuM {
    enum name
    {
        NITHISH,
        siva,
        SASI;
    }
    public static void main(String [] args)
    {
        name myEnum = name.NITHISH;
        name myEnum1 = name.siva;
        name myEnum2 = name.SASI;
        System.out.println("name 1: "+ myEnum);
        System.out.println("name 2: "+ myEnum1);
        System.out.println("name 3: "+ myEnum2);
    }
}
