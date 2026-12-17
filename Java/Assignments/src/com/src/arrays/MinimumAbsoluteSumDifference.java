package com.src.arrays;

import java.util.Arrays;

public class MinimumAbsoluteSumDifference {
    public static int minAbsoluteSumDiff(int[] nums1, int[] nums2) {
        long totalSum=0;
        int MOD=1000000007;

        int maxRed=0;
        int n=nums1.length;
        int[] sorted=nums1.clone();
        Arrays.sort(sorted);

        for(int i=0;i<n;i++)
        {
            int currDiff=Math.abs(nums1[i]-nums2[i]);
            totalSum+=currDiff;

            if(currDiff==0) continue;
            int ind=binarySearch(sorted,nums2[i]);

            if(ind<n)
            {
                int newDiff=Math.abs(sorted[ind]-nums2[i]);
                maxRed=Math.max(maxRed,currDiff-newDiff);
            }

            if(ind>0)
            {
                int newDiff=Math.abs(sorted[ind-1]-nums2[i]);
                maxRed=Math.max(maxRed,currDiff-newDiff);
            }

        }

        return (int) ((totalSum-maxRed)%MOD);
    }

    private static int binarySearch(int[] arr,int tar)
    {
        int left=0,right=arr.length;
        while(left<right)
        {
            int mid=left+(right-left)/2;
            if(arr[mid]<tar)
                left=mid+1;
            else
                right=mid;
        }
        return left;
    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{2, 4, 6, 8, 10};
        int[] nums2 = new int[]{2, 4, 6, 8, 10};
        System.out.println(minAbsoluteSumDiff(nums1,nums2));
    }
}
