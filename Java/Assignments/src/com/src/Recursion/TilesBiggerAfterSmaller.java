package com.src.Recursion;

import java.util.ArrayList;
import java.util.List;

public class TilesBiggerAfterSmaller {
    private static int countWays(int n) {
        return sol(n,new ArrayList<>());
    }
    private static int sol(int remain, List<Integer> path) {
        if(remain==0) return isValid(path)?1:0;

        int count=0;
        if(remain>=1)
        {
            path.add(1);
            count+=sol(remain-1,path);
            path.remove(path.size()-1);
        }
        if(remain>=3){
            path.add(3);
            count+=sol(remain-3,path);
            path.remove(path.size()-1);
        }
        return count;

    }

    private static boolean isValid(List<Integer> path) {
        for(int i=0;i<path.size();i++) {
            if(path.get(i)==3)
            {
                boolean oneBefore=(i>0 && path.get(i-1)==1);
                boolean oneAfter=(i<path.size()-1 && path.get(i+1)==1);
                if(!oneBefore && !oneAfter) return false;
            }
        }
        return  true;
    }

    public static long countWays2(int n) {
        if (n <= 0) return 0;
        long[] base = {0, 1, 1, 1, 3, 4, 5, 7};
        if (n <= 7) return base[n];

        long[] dp = new long[n + 1];
        System.arraycopy(base, 1, dp, 1, 7);
        for (int i = 8; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 4] + dp[i - 7];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        System.out.println("Length 3 -> " + countWays(3));
        System.out.println("Length 4 -> " + countWays(4));
        System.out.println("Length 6 -> " + countWays(6));
        System.out.println("Length 9 -> " + countWays(9));
        System.out.println("Length 10 -> " + countWays(10));
        System.out.println("Length 11-> " + countWays(11));
        System.out.println("Length 12-> " + countWays(12));
        System.out.println();
        System.out.println("Length 4 -> " + countWays2(4));
        System.out.println("Length 6 -> " + countWays2(6));
        System.out.println("Length 9 -> " + countWays2(9));
        System.out.println("Length 10 -> " + countWays2(10));
        System.out.println("Length 11-> " + countWays2(11));
        System.out.println("Length 12-> " + countWays2(12));

    }
}
