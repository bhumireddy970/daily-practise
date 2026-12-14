package com.src.DP;

public class KConcatenationMaximumSum {
    static long MOD = 1000000007L;

    public static int kConcatenationMaxSum(int[] arr, int k) {
        long totalSum = 0;
        for (int n : arr)
            totalSum += n;
        if (k == 1)
            return (int) kadane(arr, 1);
        long maxSum = kadane(arr, 2);

        if (totalSum > 0)
            maxSum += (long) (k - 2) * totalSum;
        return (int) (maxSum % MOD);
    }

    private static long kadane(int[] arr, int copies) {
        long curr = 0, max = 0;

        for (int i = 0; i < arr.length * copies; i++) {
            curr = Math.max(0, curr + arr[i % arr.length]);
            max = Math.max(max, curr);
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = new int[]{1, -2, 1};
        int k = 5;
        System.out.println(kConcatenationMaxSum(arr, k));
    }
}
