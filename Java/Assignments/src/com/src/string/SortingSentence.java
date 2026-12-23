package com.src.string;

import java.util.HashMap;
import java.util.Map;

public class SortingSentence {
    public static String sortSentence(String s) {
        String[] arr=s.split(" ");
        Map<Integer,String> map=new HashMap<>();
        for(String w:arr)
        {
            int val=Integer.parseInt(w.charAt(w.length()-1)+"");
            map.put(val,w.substring(0,w.length()-1));
        }
        StringBuilder sb=new StringBuilder();
        for(Map.Entry<Integer,String> entry:map.entrySet()
        )
        {
            sb.append(entry.getValue()).append(" ");
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        String s = "is2 sentence4 This1 a3";
        System.out.println(sortSentence(s));
    }
}
