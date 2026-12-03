package com.src.arrays;

public class MonotonicArray {
    public static boolean isMonotonic(int[] nums) {
        int inc=0;
        int dec=0;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>nums[i-1]) inc++;
            if(nums[i]<nums[i-1]) dec++;
        }
        return inc==0 || dec==0;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{6, 5, 4, 4};
        System.out.println(isMonotonic(nums));
    }
}
