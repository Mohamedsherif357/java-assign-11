package Assign_11;

import java.util.ArrayList;

public class Array_for_enhanced_loop {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<Integer>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

    
        System.out.println("for loop:");
        for (int i = 0; i < list.size(); i++) {
        	
            System.out.println(list.get(i));
        }

      
        System.out.println("enhanced for loop:");
        
        for (Integer num : list) {
        	
            System.out.println(num);
            
            
            
            
            
            
            
            
            
        }
    }
}
