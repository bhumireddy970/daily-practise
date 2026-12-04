package com.src.string;

import java.util.Arrays;

public class NumberofSegmentsString {
    public static int countSegments(String s) {
        if(s.equals("")) return 0;
        String[] arr=s.split(" ");
        int count=0;
        System.out.println(Arrays.toString(arr));
        for(String str : arr)
            if(str!="") count++;
        return count;
    }

    public static void main(String[] args) {
        System.out.println(countSegments(", , , ,        a, eaefa"));
    }

}
