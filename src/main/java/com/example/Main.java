package com.example;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,1,1,2,2,3,3,3,3,4,4,4,4,4,5,6,6,6,6,7,7,7,7,7,9,9,9,9,10,10};
        deleteRepeatingNumbers(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void deleteRepeatingNumbers(int[] arr) {
        if (arr.length == 0) return;

        int l = 0;
        for (int r = 1; r < arr.length; r++) {
            if (arr[r] != arr[l]) {
                l++;
                arr[l] = arr[r];
            }
        }

        for (int i = l + 1; i < arr.length; i++) {
            arr[i] = 0;
        }
    }
}