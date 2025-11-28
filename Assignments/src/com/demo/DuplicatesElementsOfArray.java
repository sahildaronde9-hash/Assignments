package com.demo;

public class DuplicatesElementsOfArray {
    public static void main(String[] args) {
        int[] arr = {10, 40, 10, 90, 20, 40, 50, 90, 60};
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println("Duplicate Elements: " + arr[i]);
                }
            }
        }
    }
}
