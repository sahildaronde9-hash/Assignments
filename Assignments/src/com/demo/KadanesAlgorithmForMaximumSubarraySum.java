package com.demo;

public class KadanesAlgorithmForMaximumSubarraySum {
    public static void main(String[] args) {

        int[] numbs = {2, 1, -3, 7, 9, 2, 10, -6, 3, -1};
        System.out.println(maxSubArray(numbs));
    }

    public static int maxSubArray(int[] numbs) {
        int currentSum = 0;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < numbs.length; i++) {
            currentSum = currentSum + numbs[i];
            if (currentSum > max) {
                max = currentSum;
            }
            if (currentSum < 0) {
                currentSum = 0;
            }
        }
        return max;
    }
}
