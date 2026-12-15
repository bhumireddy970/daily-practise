package com.src.math;

import java.util.ArrayList;
import java.util.List;

public class PermutationSequence {
    public static String getPermutation(int n, int k) {
        List<Integer> list=new ArrayList<>();
        int fact=1;
        for(int i=1;i<n;i++)
        {
            list.add(i);
            fact*=i;
        }
        list.add(n);
        String ans="";
        k=k-1;
        while(true)
        {
            ans+=list.get(k/fact);
            list.remove(k/fact);

            if(list.size()==0) break;

            k=k%fact;
            fact=fact/list.size();
        }

        return ans;
    }

    public static void main(String[] args) {
        System.out.println(getPermutation(3,3));
    }
}
