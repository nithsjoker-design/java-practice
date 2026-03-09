package java__encapsulation;

 class vehicle {
    private String bike;
    private int mileage;

    public String getBike()
    {
        return bike;
    }
    public int getMileage()
    {
        return mileage;
    }
    
    public void setBike(String bike)
    {
        this.bike = bike;
    }
    
    public void setMileage(int mileage)
    {
       if(mileage<30)
        {
            this.mileage= mileage;
        }
        else{
            System.out.println("this bike is not fit for daily use!!");
        } 
    }
    public static void main(String[] args)
    {
        vehicle obj = new vehicle();
        obj.setBike("duke");
        obj.setMileage(35);

        System.out.println("the bike is "+obj.getBike());
        System.out.println("the bike mileage is :"+obj.getMileage());

    }
}
