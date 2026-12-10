package com.src.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ReplaceElementsinArray {
    public static int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }
        for(int [] row:operations)
        {
            int oldVal=row[0];
            int newVal=row[1];

            int ind=map.get(oldVal);
            nums[ind]=newVal;

            map.remove(oldVal);
            map.put(newVal,ind);
        }
        return nums;
    }

    public static int[] arrayChange2(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = operations.length-1; i >=0 ; i--)
            map.put(operations[i][0], map.getOrDefault(operations[i][1], operations[i][1]));

        for (int i = 0; i < nums.length; i++)
            nums[i]=map.getOrDefault(nums[i], nums[i]);

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 4, 6};
        int[][] operations = new int[][]{{1, 3}, {4, 7}, {6, 1}};
        System.out.println(Arrays.toString(arrayChange(nums, operations)));
        int[] nums1 = new int[]{1, 2, 4, 6};
        int[][] operations1 = new int[][]{{1, 3}, {4, 7}, {6, 1}};
        System.out.println(Arrays.toString(arrayChange2(nums1, operations1)));
    }
}

