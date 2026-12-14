package com.src.DP;

public class TribonacciNumber {
    public static int tribonacci(int N) {
        if(N==0) return 0;
        if(N==1 || N==2) return 1;
        int n=0,n1=1,n2=1;
        for(int i=3;i<=N;i++)
        {
            int temp=n+n1+n2;
            n=n1;
            n1=n2;
            n2=temp;
        }
        return n2;
    }

    public static void main(String[] args) {
        System.out.println(tribonacci(25));
    }
}
