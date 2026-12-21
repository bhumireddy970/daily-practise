package com.src.string;

public class ConverttoBaseMinus2 {
    public static String baseNeg2(int n) {
        if(n==0) return "0";
        StringBuilder sb=new StringBuilder();
        while(n!=0)
        {
            int rem=n%-2;
            n/=-2;
            if(rem<0)
            {
                rem+=2;
                n++;
            }
            sb.append(rem);
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(baseNeg2(4));
    }
}
