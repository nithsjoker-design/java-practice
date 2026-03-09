package JAVA_LOOP;

public class calculatorpatterndec20 {
    public static void main(String[] args) {
        int rows=3;
        int col=3;
        int currentnum =1;
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<col; j++)
            {
                System.out.print(currentnum+" "); 
                currentnum++;
            }      
            System.out.println();
        }
        System.out.println("***********************");
        int nextCrrentnum =9;
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<col; j++)
            {
                System.out.print(nextCrrentnum+" ");
                nextCrrentnum--;
            }      
            System.out.println();
        }
    } 
    
}
