package com.src.greedy;

import java.util.HashMap;

public class SplitArrayintoConsecutiveSubsequences {
    public static boolean isPossible(int[] nums) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        int min=0,max=0;
        for(int n : nums)
        {
            freq.put(n,freq.getOrDefault(n,0)+1);
            min=Math.min(min,n);
            max=Math.max(max,n);
        }

        int a=0,b=0,c=0;
        for(int i=min;i<=max+1;i++)
        {
            int f=freq.getOrDefault(i,0);
            if(f<a+b) return false;
            int old=a;
            a=Math.max(0,f-a-b-c);
            b=old;
            c=f-a-b;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4, 4, 5};
        System.out.println(isPossible(nums));
    }
}
