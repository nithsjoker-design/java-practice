package java__encapsulation;

class Comapany
{
    private String employeeName;
    private int employeeExperience;

    public String getEName()
    {
       return employeeName; 
    }
    public int getEExperience()
    {
        return  employeeExperience;
    }

    public void setEName(String employeeName )
    {
        this.employeeName=employeeName;
    }
    public void setEExperience(int employeeExperience)
    {
        if(employeeExperience<60 && employeeExperience>18)
        {
        this.employeeExperience=employeeExperience;
        }
        else
        {
            System.out.println("Not eligible to work");
        }
    }
    public static void main(String[] args) {
        Comapany obj = new Comapany();
        obj.setEName("nithish");
        obj.setEExperience(21);
        obj.setEExperience(61);
        

        System.out.println("Name of the employee: "+obj.getEName());
        System.out.println("Experience of the employee: "+obj.getEExperience());
    }
}