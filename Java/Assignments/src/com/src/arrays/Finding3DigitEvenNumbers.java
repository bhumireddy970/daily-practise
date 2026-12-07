package com.src.arrays;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

public class Finding3DigitEvenNumbers {
    public static int[] findEvenNumbers(int[] digits) {
        Set<Integer> set= new TreeSet<>();
        int n=digits.length;
        for(int i=0;i<n;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                for(int k=j+1;k<n;k++)
                {
                    addIfValid(set, digits[i], digits[j], digits[k]);
                    addIfValid(set, digits[i], digits[k], digits[j]);
                    addIfValid(set, digits[j], digits[i], digits[k]);
                    addIfValid(set, digits[j], digits[k], digits[i]);
                    addIfValid(set, digits[k], digits[i], digits[j]);
                    addIfValid(set, digits[k], digits[j], digits[i]);
                }
            }
        }
        int[] arr = new int[set.size()];
        int idx = 0;
        for (int num : set) {
            arr[idx++] = num;
        }
        return arr;
    }

    public static void addIfValid(Set<Integer> set,int d1,int d2,int d3)
    {
        if(d1!=0 && d3%2==0)
            set.add(d1*100+d2*10+d3);
    }

    public static void main(String[] args) {
        int[] digits = new int[]{2, 2, 8, 8, 2};
        System.out.println(Arrays.toString(findEvenNumbers(digits)));
    }
}
