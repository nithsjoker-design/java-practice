class dec26multiple_of_3
{
    public static int cube(int i)
    {
    int j =i*i*i;
    return j;
   }
public static void main(String[] args)
{
    int N= Integer.parseInt(args[0]);
    System.out.println("cube of iterative numbers:");
    for(int i=1; i<=N; i++)
    {   
        
        System.out.println(i+" "+cube(i));
    }
}
}