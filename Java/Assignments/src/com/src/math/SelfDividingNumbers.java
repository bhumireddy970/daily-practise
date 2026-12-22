package com.src.math;

import java.util.ArrayList;
import java.util.List;

public class SelfDividingNumbers {
    public static List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result=new ArrayList<>();

        for(int i=left;i<=right;i++)
        {
            int temp=i;
            while(temp>0)
            {
                int rem=temp%10;
                if(rem==0 || i%rem!=0) break;
                temp/=10;
            }
            if(temp==0) result.add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int left = 47;
        int right = 85;
        System.out.println(selfDividingNumbers(left,right));
    }
}
