package com.leetcode.ctci.recursionAndDynamicProgramming;

import java.util.Arrays;
import java.util.List;

public class HomeWork1 {
    public static void main(String a[]) {
        Integer[] points = new Integer[] { 1, 2, 3, 4, 5 };
        System.out.println(homeWork(4, Arrays.asList(points)));
    }

    public static int homeWork(int threshold, List<Integer> points)
    {
        if(points.size()==0)
            return 0; //Meaning 0 problems to be solved.

        int Number_of_problems = 0; //count which will be returned in the last.
        int minimum = points.get(0); //atleast one element exists in list.
        int maximum = points.get(0); //atleast one element exists in list.

        //So traverse the given list
        int listSize = points.size();
        int index = 0;
        while(index < listSize)
        {
            //First capture the minimum and maximum value by traversing the list.
            if((minimum > points.get(index)))   //checking min value for each index and updating.
                minimum = points.get(index);

            if((maximum < points.get(index)))   //maximum should be greater value.
                maximum = points.get(index);

            //Now, since min & max are available check for threshold.
            if(maximum-minimum >= threshold)
                break;
            else
                ++Number_of_problems;  //value beyond threshold so no point of traversing beyong the list.
            index++;
        }
        return Number_of_problems;
    }
}
