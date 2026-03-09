package JAVA_LOOP;

public class forloopPrimeNumber {

    public static void main(String [] args)
    {

        for(int j = 2; j <=10; j++)
        {
            boolean isPrime=true;
            for(int i=2; i<=Math.sqrt(j);i++)
            {
                System.out.println(j);
                if (j % i == 0) 
                    {
                    System.out.println(j);
                    isPrime= false;
                    break;
                }
            }
            if(isPrime)
            {
        System.out.print("prime numbers:");

                System.out.print(j+" ");
            }
        }
    }
    
}
