package JAVA.JAVA_THIS;

    class jan2thisnum {
    int Rollnum =731521;
    int balancerollnum;
    jan2thisnum(int Rollnum, int balancerollnum)
    {
        Rollnum=Rollnum;
        this.balancerollnum=balancerollnum;
    }
    public void display()
    {
        System.out.println("full register num: "+Rollnum+balancerollnum);
    }
    public static void main(String[] args)
    {
        jan2thisnum obj = new jan2thisnum(0,55);
        obj.display();
    }
}
