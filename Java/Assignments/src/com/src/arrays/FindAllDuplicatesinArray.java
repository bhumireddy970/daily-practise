package com.src.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FindAllDuplicatesinArray {
    public static List<Integer> findDuplicates(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int n : nums)
            map.put(n,map.getOrDefault(n,0)+1);
        List<Integer> list=new ArrayList<>();
        for(Map.Entry<Integer,Integer> e : map.entrySet())
        {
            if(e.getValue()>1) list.add(e.getKey());
        }
        return list;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println(findDuplicates(nums));
    }
}
