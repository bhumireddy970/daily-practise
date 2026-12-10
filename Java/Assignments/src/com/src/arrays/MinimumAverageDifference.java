package com.src.arrays;

public class MinimumAverageDifference {
    public static int minimumAverageDifference(int[] nums) {
        int n=nums.length,ind=0;
        long minAvg=Integer.MAX_VALUE;
        long sum=0;
        for(int num : nums)
            sum+=num;
        long leftSum=0,rightSum=sum;
        for(int i=0;i<n;i++)
        {
            leftSum+=nums[i];
            rightSum-=nums[i];
            long diff=0;
            if(i<n-1)
                diff=Math.abs((leftSum/(i+1))-rightSum/(n-1-i));
            else
                diff=(sum/n);

            if(minAvg==diff) continue;
            if(minAvg>diff)
            {
                minAvg=diff;
                ind=i;
            }
        }
        return ind;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{2, 5, 3, 9, 5, 3};
        System.out.println(minimumAverageDifference(nums));
    }
}
