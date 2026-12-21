package com.src.string;

public class BinaryStringWithSubstringsRepresenting1ToN {
    public static boolean queryString(String s, int n) {
        for(int i=1;i<=n;i++)
        {
            String str=Integer.toBinaryString(i);
            if(!s.contains(str)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "0110";
        int n = 3;
        System.out.println(queryString(s,n));
    }
}
