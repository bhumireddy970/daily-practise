package com.src.arrays;

import java.util.HashMap;
import java.util.Map;

public class DegreeofArray {
    public static int findShortestSubArray(int[] nums) {
        Map<Integer,Integer> count=new HashMap<>();
        Map<Integer,Integer> firstSeen=new HashMap<>();
        int minLen=0;
        int maxFreq=0;
        for(int i=0;i<nums.length;i++)
        {
            firstSeen.putIfAbsent(nums[i],i);

            int currCount=count.getOrDefault(nums[i],0)+1;
            count.put(nums[i],currCount);

            if(currCount>maxFreq){
                maxFreq=currCount;
                minLen=i-firstSeen.get(nums[i])+1;
            }

            if(currCount==maxFreq){
                minLen=Math.min(minLen,i-firstSeen.get(nums[i])+1);
            }
        }
        return minLen;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 2, 3, 1};
        System.out.println(findShortestSubArray(nums));
    }
}
