package com.src.string;

public class CountValidSubstringsII {
    public static long countValidSubstrings(String s) {
        long ans=0,lasta=-1,lastab=-1,lastabc=-1;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='a') lasta=i;
            else if(c=='b' && lasta!=-1) {
                lastab=Math.max(lastab,lasta);
            }
            else if(c=='c' && lastab!=-1)
            {
                lastabc=Math.max(lastabc,lastab);
            }
            ans+=i-lastabc;

        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "abac";
        System.out.println(countValidSubstrings(s));
    }
}
