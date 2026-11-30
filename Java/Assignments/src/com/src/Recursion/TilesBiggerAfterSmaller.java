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

    public static void main(String[] args) {
        System.out.println("Length 3 -> " + countWays(3));
        System.out.println("Length 4 -> " + countWays(4));
        System.out.println("Length 6 -> " + countWays(6));
        System.out.println("Length 8 -> " + countWays(9));

    }
}
