package ANONYMOUS;

class black {
    void noName()
    {
        System.out.println("user name found");
    }
}
class mainnoname
{
    public static void main(String[]args)
    {
         black obj = new black() {
        public void noName()
        {
            System.out.println("no name user not found!");
        }
    };
        obj.noName();
    }
}
