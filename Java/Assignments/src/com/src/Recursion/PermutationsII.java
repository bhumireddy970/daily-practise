package com.src.Recursion;

import java.util.ArrayList;
import java.util.List;

public class PermutationsII {
    public static List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        boolean[] visited=new boolean[nums.length];
        sol(nums,temp,visited,result);
        return result;
    }

    private static void sol(int[] nums, List<Integer> temp, boolean[] visited, List<List<Integer>> result) {
        if(temp.size()==nums.length) result.add(new ArrayList<>(temp));

        for(int i=0;i<nums.length;i++){
            if(visited[i]) continue;
            if(i>0 && nums[i]==nums[i-1] && !visited[i-1]) continue;
            visited[i]=true;
            temp.add(nums[i]);
            sol(nums,temp,visited,result);
            visited[i]=false;
            temp.remove(temp.size()-1);
        }

    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 1, 2};
        System.out.println(permuteUnique(nums));
    }
}
