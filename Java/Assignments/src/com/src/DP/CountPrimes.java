package com.src.DP;

public class CountPrimes {
    public static int countPrimes(int n) {
        if(n<2) return 0;
        int count=0;
        boolean[] isComp=new boolean[n];
        for(int i=2;i<n;i++)
        {
            if(!isComp[i])
            {
                count++;

                if((long)i*i<n)
                {
                    for(int j=i*i;j<n;j+=i)
                        isComp[j]=true;
                }
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countPrimes(50));
    }
}
