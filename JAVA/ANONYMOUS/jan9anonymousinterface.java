package ANONYMOUS;

class Anonymouss  {
void unknown()
{
    int a=8;
    int b=2;
}    
}
class mainAnonymous1
{
        public static void main(String [] args)
    {
        Anonymouss obj = new Anonymouss() {
            public void unknown()
            {
                int a=9;
                int b=1;
                int c=a+b;
                System.out.println("the Anonymous user id "+c);
            }
        };
        obj.unknown();
    }
}