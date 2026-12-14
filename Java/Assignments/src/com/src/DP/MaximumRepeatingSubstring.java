package com.src.DP;

public class MaximumRepeatingSubstring {
    public static int maxRepeating(String sequence, String word) {
        StringBuilder sb = new StringBuilder(word);
        int c = 0;
        while (sequence.contains(sb.toString())) {
            c++;
            sb.append(word);
        }
        return c;
    }

    public static void main(String[] args) {
        String sequence = "ababc";
        String word = "ba";
        System.out.println(maxRepeating(sequence, word));
    }
}
