package com.src.arrays;

public class ShortestCompletingWord {
    public static String shortestCompletingWord(String licensePlate, String[] words) {
        int[] freq=new int[26];
        String res="";
        for(char c : licensePlate.toLowerCase().toCharArray())
            if(Character.isLetter(c))
                freq[c-'a']++;

        for(String word : words){
            int[] count=new int[26];
            for(char c : word.toLowerCase().toCharArray())
                count[c-'a']++;

            boolean isValid=true;

            for(int i=0;i<26;i++)
            {
                if(count[i]<freq[i]){
                    isValid=false;
                    break;
                }
            }

            if(isValid && (res.isEmpty() || res.length()>word.length()))
                res=word;
        }

        return res;
    }

    public static void main(String[] args) {
        String licensePlate = "1s3 PSt";
        String[] words = new String[]{"step", "steps", "stripe", "stepple"};

        System.out.println(shortestCompletingWord(licensePlate, words));
    }
}
