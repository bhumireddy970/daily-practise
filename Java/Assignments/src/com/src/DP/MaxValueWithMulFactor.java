package com.src.DP;

import java.util.Arrays;

public class MaxValueWithMulFactor {
    public static long maxValue(int [] v,int c)
    {
        int n = v.length;
        long [][] dp=new long[n][c+1];
        for(int i=0;i<n;i++)
            Arrays.fill(dp[i],Long.MIN_VALUE);

        return sol(v,0,1,c,dp);
    }

    public static long sol(int [] v,int i,int fac,int c,long[][] dp)
    {
        if(i==v.length) return 0;
        if(dp[i][fac]!=Long.MIN_VALUE) return dp[i][fac];

        long skip=sol(v,i+1,1,c,dp);
        int nextFactor=Math.min(fac+1,c);
        long take= (long) v[i] *fac+sol(v,i+1,nextFactor,c,dp);

        return dp[i][fac]=Math.max(skip,take);
    }

    public static void main(String[] args) {
        int[] arr = {2, -4, -1, 5, 5};
        int c = 3;
        System.out.println(maxValue(arr,c));
    }
}
