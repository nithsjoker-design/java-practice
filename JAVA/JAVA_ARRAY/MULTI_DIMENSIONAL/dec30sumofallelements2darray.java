package JAVA_ARRAY.MULTI_DIMENSIONAL;

import java.util.Scanner;

public class dec30sumofallelements2darray {
    public static void main(String [] args)
    {
        Scanner sn = new Scanner(System.in); 
        
        System.out.print("enter the rows: ");
        int rows = sn.nextInt();

        System.out.print("enter the columns: ");
        int cols = sn.nextInt();

        int [][] arr = new int[rows][cols];

        System.out.println("enter the elements of array: ");
        
        for(int i=0; i<rows; i++)  
        {
            for(int j=0; j<cols; j++)
            {
                 arr[i][j]= sn.nextInt();
            }
        }

        int sum=0;
        for(int i =0 ; i<rows; i++){
           for(int j=0; j<cols; j++)
           {
            sum+= arr[i][j];
           }
        }
        System.out.println("the sum of all array element are: " + sum);
        sn.close();
    }
        
}
