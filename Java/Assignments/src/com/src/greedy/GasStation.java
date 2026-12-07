package com.src.greedy;

public class GasStation {
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, currGas = 0, start = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalGas += diff;
            currGas += diff;
            if (currGas < 0) {
                currGas = 0;
                start = i + 1;
            }
        }

        return totalGas >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        int[] gas = new int[]{1, 2, 3, 4, 5};
        int[] cost = new int[]{3, 4, 5, 1, 2};

        System.out.println(canCompleteCircuit(gas, cost));
    }
}
