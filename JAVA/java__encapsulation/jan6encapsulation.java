package java__encapsulation;

 class Employee {
    private String work;
     private int timing; 

     public String getWork()
     {
        return work;
     }
      public int getTiming()
      {
        return timing;
      }
      public void setWork(String work)
      {
        this.work=work;
      }
      public void setTiming(int timing)
      {
        this.timing= timing;
      }
      public static void main(String[] args)
      {
        Employee obj = new Employee();
        obj.setWork("** Developer **");
        obj.setTiming(9);

        System.out.println("The role for emplyees: " +obj.getWork());
        System.out.println("the working time for employees: ** "+obj.getTiming()+ " **");
      }

}
