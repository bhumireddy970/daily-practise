package com.src.string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LetterCombinationsPhoneNumber {
    public static List<String> letterCombinations(String digits) {
        List<String> result=new ArrayList<>();
        int n=digits.length();
        if(n==0) return result;
        result.add("");
        Map<Character,String> map=new HashMap<>();
        map.put('2',"abc");
        map.put('3',"def");
        map.put('4',"ghi");
        map.put('5',"jkl");
        map.put('6',"mno");
        map.put('7',"pqrs");
        map.put('8',"tuv");
        map.put('9',"wxyz");

        for(int i=0;i<n;i++)
        {
            String letter=map.get(digits.charAt(i));

            List<String> temp=new ArrayList<>();
            for(int j=0;j<result.size();j++)
            {
                for(int k=0;k<letter.length();k++)
                {
                    temp.add(result.get(j)+letter.charAt(k));
                }
            }
            result=temp;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(letterCombinations("2"));
    }
}
