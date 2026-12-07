package com.src.greedy;

import java.util.HashMap;
import java.util.Map;

public class LongestPalindrome {
    public static int longestPalindrome(String s) {
        int odd=0;
        Map<Character,Integer> map=new HashMap<>();
        for(char c : s.toCharArray())
        {
            map.put(c,map.getOrDefault(c,0)+1);
            if(map.get(c)%2==1) odd++;
            else odd--;
        }

        if(odd>1)
            return s.length()-odd+1;
        return s.length();
    }
    public static void main(String[] args) {
        String s = "abccccdd";
        System.out.println(longestPalindrome(s));
    }
}
