package com.src.DP;

public class DecodeWays {
    public static int numDecodings(String s) {
        int dp1=1,dp2=0,n=s.length();
        for(int i=n-1;i>=0;i--)
        {
            int dp=s.charAt(i)=='0'?0:dp1;
            if(i<(n-1) && (s.charAt(i)=='1' ||s.charAt(i)=='2' && s.charAt(i+1)<'7'))
                dp+=dp2;
            dp2=dp1;
            dp1=dp;
        }
        return dp1;
        // Integer[] dp=new Integer[s.length()];

        // return s.length()==0?0:sol(0,s,dp);
    }
    // public static int sol(int p,String s,Integer[] dp)
    // {
    //     if(p==s.length()) return 1;
    //     if(s.charAt(p)=='0') return 0;
    //     if(dp[p]!=null) return dp[p];
    //     int res=sol(p+1,s,dp);
    //     if(p<(s.length()-1) && (s.charAt(p)=='1' ||s.charAt(p)=='2' && s.charAt(p+1)<'7'))
    //         res+=sol(p+2,s,dp);
    //     return dp[p]=res;
    // }
    public static void main(String[] args) {
        System.out.println(numDecodings("226"));
    }
}
