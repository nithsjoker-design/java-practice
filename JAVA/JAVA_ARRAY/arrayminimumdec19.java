package JAVA_ARRAY;

public class arrayminimumdec19 {
    public static void main(String[] args) {
        int[] nums={957,99,77,4,3,23,1};

        int mini = nums[0];
        for(int i=0; i<nums.length; i++)
        {
            if(nums[i]< mini)
            {
                mini = nums[i];
                 System.out.println("the minimum value is:" +mini);
            }
        }
         System.out.println("the final minimum value is:" + mini);
       
    }
    
}
