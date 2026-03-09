package JAVA_ARRAY.MULTI_DIMENSIONAL;

public class dec30nestedloopij {
    public static void main(String[] args) {
        int[][] grid = {{11,12}, {33,47},{59,6}};

        for(int i=0; i<grid.length; i++)
        {
            for(int j=0; j<grid[i].length; j++)
            {
                System.out.println(" "+grid[i][j]);
            }
        }
    }
    
}
