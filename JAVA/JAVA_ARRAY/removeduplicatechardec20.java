package JAVA_ARRAY;
//duplicate

import java.util.ArrayList;
import java.util.List;

public class removeduplicatechardec20 {
    public static void main(String[] args) {
        
    {
        char [] num ={'a','b','c','a','b'};
        List<Character> test = new ArrayList<>();
        for (char c : num) {
            test.add(c); // Autoboxing occurs here
        }
        for(int i=0; i<test.size(); i++)
        {
            for(int j=i+1; j<test.size(); j++)
            {  
                if (num[i]==num[j]) {   
                        test.remove(j);
                        j--;
                }
            }
        }
        System.out.println(test);
    }   
}}
