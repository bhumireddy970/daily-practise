package com.src.arrays;

import java.util.Arrays;

public class ValidTriangleNumber {
    public static int triangleNumber(int[] nums) {
        int count=0;
        Arrays.sort(nums);
        for(int i=nums.length-1;i>=2;i--)
        {
            int j=0;
            int k=i-1;
            while(j<k)
            {
                if(nums[i]<nums[j]+nums[k]){
                    count+=(k-j);
                    k--;
                }else
                    j++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 2, 3, 4};
        System.out.println(triangleNumber(nums));
    }
}
