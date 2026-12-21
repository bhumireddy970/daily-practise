package com.src.string;

public class SubsequenceAfterOneReplacement {
    public static boolean canMakeSubsequence(String s, String t) {
        int a=0,b=0,n=s.length();
        for(char c : t.toCharArray())
        {
            if(c==s.charAt(a)) a++;
            a=Math.max(a,b+1);
            if(c==s.charAt(b)) b++;
            if(a==n) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String s = "cat";
        String t = "chat";
        System.out.println(canMakeSubsequence(s, t));
    }
}
