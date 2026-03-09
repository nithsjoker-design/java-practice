package JAVA_ARRAY;

public class arrayduplicatedec19 {
    public static void main(String[] args) {
        int [] nums ={1,3,5,3,1};

        for(int i=0; i<nums.length; i++)
        {
            for(int j=i+1; j<nums.length; j++ )
            {
                if(nums[i]==nums[j])
                {
                    System.out.println("The duplicates numbers are:"+ nums[i]);
                }
            }
        }
        
    }
    
}
