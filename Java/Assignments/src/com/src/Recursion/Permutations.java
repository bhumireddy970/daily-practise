package com.src.Recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutations {
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        sol(nums,temp,result);
        return result;
    }
    public static void sol(int[] nums,List<Integer> temp,List<List<Integer>> result) {
        if (temp.size() == nums.length) result.add(new ArrayList<>(temp));

        for (int num : nums) {
            if (temp.contains(num)) continue;
            temp.add(num);
            sol(nums, temp, result);
            temp.remove(temp.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        System.out.println(permute(nums));
    }
}
