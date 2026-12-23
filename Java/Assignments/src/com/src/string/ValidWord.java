package com.src.string;

public class ValidWord {
    public static boolean isValid(String word) {
        if(word.length()<3) return false;
        int vow=0,con=0;
        for(char c : word.toCharArray())
        {
            if(Character.isLetter(c)){
                char lower = Character.toLowerCase(c);
                if("aeiou".indexOf(lower)!=-1) vow++;
                else con++;
            }
            else if (!Character.isDigit(c)) return false;
        }

        return vow!=0 && con!=0;
    }

    public static void main(String[] args) {
        String word = "234Adas";
        System.out.println(isValid(word));
    }
}
