package Assign_11;

import java.util.ArrayList;

public class Find_sum_all_element_arraylist {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

      
        list.add(70);
        list.add(78);
        list.add(68);
        list.add(45);
        list.add(59);

        int sum = 0;

           for (Integer num : list) {
            sum = sum + num;
        }

        System.out.println("Sum of ArrayList: " + sum);
    }
}
