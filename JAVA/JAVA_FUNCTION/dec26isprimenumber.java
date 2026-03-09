

public class dec26isprimenumber {
  
    public static boolean primo(int j)
    { 
        if (j<=1) {
            return false;
        }
        if(j==2)
        {
            return true;
        }
        if(j %2==0)
        {
            return false;
        }
        for(int i=3; i<=Math.sqrt(j);i++)
        {
            if(j %i==0)
            {
                return false;
            }
        }
        return true;
        
        }
    public static void main(String[] args) {
        System.out.println(primo(1));
        System.out.println(primo(2));
        System.out.println(primo(5));
        System.out.println(primo(8));
    }
}
