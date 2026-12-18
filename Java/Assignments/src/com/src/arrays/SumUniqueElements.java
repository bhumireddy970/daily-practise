package com.src.arrays;

import java.util.HashMap;
import java.util.Map;

public class SumUniqueElements {
    public static int sumOfUnique(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        int sum=0;
        for(int num : nums)
        {
            int freq=map.getOrDefault(num,0)+1;
            map.put(num,freq);
            if(freq==1) sum+=num;
            else if(freq==2) sum-=num;

        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 1, 1, 2, 1};
        System.out.println(sumOfUnique(nums));
    }
}
