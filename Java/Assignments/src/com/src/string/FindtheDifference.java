package com.src.string;

public class FindtheDifference {
    public static char findTheDifference(String s, String t) {
        int freq[]=new int[26];
        for(char c:s.toCharArray())
            freq[c-'a']++;
        for(char c:t.toCharArray())
            freq[c-'a']--;
        for(int i=0;i<26;i++)
            if(freq[i]==-1) return (char) ('a'+i);
        return  ' ';
    }

    public static char findTheDifference2(String s, String t) {
        char res=0;
        for(int i=0;i<s.length();i++)
            res^=s.charAt(i)^t.charAt(i);
        res^=t.charAt(t.length()-1);
        return  res;
    }

    public static void main(String[] args) {
        System.out.println(findTheDifference("ab","aab"));
        System.out.println(findTheDifference2("ab","aba"));
    }
}
