package com.src.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinMoves {
    public static int minMoves(List<Integer> arr) {
        int movesLeft = 0;
        int movesRight = 0;
        int zerosCount = 0;
        int onesCount = 0;

        for (int num : arr) {
            if (num == 0) {
                zerosCount++;
                movesRight += onesCount;
            } else {
                onesCount++;
                movesLeft += zerosCount;
            }
        }

        return Math.min(movesLeft, movesRight);
    }

    public static void main(String[] args) {
        System.out.println(minMoves(new ArrayList<>(Arrays.asList(1,0,1,1,0,0,0,0))));
    }
}
