package com.src.string;

public class Pangram {
    public static boolean checkIfPangram(String sentence) {
        if(sentence.length()<26) return false;
        int[] freq=new int[26];
        int sum=0;
        for(char c: sentence.toCharArray())
            freq[c-'a']++;
        for(int num : freq)
            if(num==0) return false;

        return true;
    }

    public static void main(String[] args) {
        System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog  "));
    }
}
