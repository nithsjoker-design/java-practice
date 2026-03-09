package JAVA_ARRAY;

public class multidimenarray {
    public static void main(String[] args) {
        int arr[][] ={{1,2,3,4}, {5,6,7},{8,9,0}};
        for(int i=0; i<=3; i++)
        {
            for(int j=0;j<=5;j++)
            {
                System.out.println(arr[i][j]+"");

            }
            System.out.println();
        }
        System.out.println("the index array on:"+ arr[1][2]);
    }
    
}
