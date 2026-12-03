package com.src.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DuplicateZeros {
    public static void duplicateZeros(int[] arr) {
        List<Integer> list=new ArrayList<>();
        for(int num : arr){
            list.add(num);
            if(num==0)
                list.add(0);
        }

        for(int i=0;i<arr.length;i++)
            arr[i]=list.get(i);

    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, 0, 2, 3, 0, 4, 5, 0};
        duplicateZeros(arr);
        System.out.println(Arrays.toString(arr));
    }
}
