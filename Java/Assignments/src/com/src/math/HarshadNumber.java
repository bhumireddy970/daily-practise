package com.src.math;

public class HarshadNumber {
    public static int sumOfTheDigitsOfHarshNumber(int x) {
        int sum=0;
        int temp=x;
        while(temp>0)
        {
            int rem=temp%10;
            sum+=rem;
            temp/=10;
        }
        return x%sum==0? sum : -1;
    }

    public static void main(String[] args) {
        System.out.println(sumOfTheDigitsOfHarshNumber(18));
    }
}
