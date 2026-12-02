package com.src.string;

import java.util.ArrayList;
import java.util.Arrays;

public class KeyboardRow {
    public static String[] findWords(String[] words) {
        ArrayList<String> result = new ArrayList<>();
        String str1="qwertyuiop";
        String str2="asdfghjkl";
        String str3="zxcvbnm";
        for(String word:words){
            if(isWord(word,str1) || isWord(word,str2) || isWord(word,str3)){
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }
    public static boolean isWord(String word,String row){
        for (char c : word.toCharArray()){
            if(row.indexOf(Character.toLowerCase(c))==-1) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] words = new String[]{"Hello", "Alaska", "Dad", "Peace"};
        System.out.println(Arrays.toString(findWords(words)));
    }
}
