package com.src.DP;

public class MinimumSizeSubarraySum {
    public static int minSubArrayLen(int target, int[] nums) {
        int currSum=0,left=0,n=nums.length,min=Integer.MAX_VALUE;
        for(int right=0;right<n;right++)
        {
            currSum+=nums[right];
            while(currSum>=target)
            {
                min=Math.min(min,right-left+1);
                currSum-=nums[left++];
            }
        }

        return min==Integer.MAX_VALUE?0:min;
    }

    public static void main(String[] args) {
        int target = 7;
        int[] nums = new int[]{2, 3, 1, 2, 4, 3};
        System.out.println(minSubArrayLen(target, nums));
    }
}
