package JAVA_ARRAY;
//highest num array

public class largestnumberdec20_1 {
    public static void main(String[] args) {
        int [] num ={112,3,44,566,8};
        int largest = num[0];
        for(int highh: num)
        {
            if(largest<highh)
            {
                largest=highh;
            }
        }
        System.out.println("the larger num is:" +largest);
    }
    
}
