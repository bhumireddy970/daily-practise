package com.src.string;

import java.util.Arrays;

public class NumberLinesWriteString {
    public static int[] numberOfLines(int[] widths, String s) {
        int lines=0,px=0;
        for(char c : s.toCharArray())
        {
            int val=widths[c-'a'];
            if(px+val<=100)
            {
                lines=lines;
                px=px+val;
            }
            else{
                lines=lines+1;
                px=val;
            }
        }

        return new int[]{lines+1,px};
    }

    public static void main(String[] args) {
        int[] widths = new int[]{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        String s = "abcdefghijklmnopqrstuvwxyz";
        System.out.println(Arrays.toString(numberOfLines(widths, s)));
    }
}
