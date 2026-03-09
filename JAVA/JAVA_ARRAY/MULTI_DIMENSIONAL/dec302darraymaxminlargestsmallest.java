package JAVA_ARRAY.MULTI_DIMENSIONAL;

public class dec302darraymaxminlargestsmallest {
    public static void main(String[] args)
    {
    int [][] vrr ={{1,2,3},{4,5,6},{7,98,8}};
    int max= vrr[0][0];
    int min =vrr[0][0];

    for(int i=0; i<vrr.length; i++)
    {
        for(int j=0; j<vrr[i].length; j++)
        {
            if(vrr[i][j]>max)
            {
            max= vrr[i][j];
            }
           if(vrr[i][j]<min)
             { 
            min =vrr[i][j];
            }
        }
        System.out.println("the maximum value is : " +max);
        System.out.println("the minimum value is : " + min);
    }
    }

}
