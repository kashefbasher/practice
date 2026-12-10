package com;

import java.util.*;

public class Algos {

    void sumNumbers() {

        int num = 51234;
        int sum = 0;

        while(num > 0) {
            sum += num%10;
            num = num/10;
        }
        System.out.println(sum);
    }

    static void sumElements() {

        int sum = 7;
        int array[] = {2, 4, 3, 5, 6, -2, 4, 7, 8, 9};

        for(int i=0; i<array.length; i++) {
            int val = array[i];

            for(int j=1; j<array.length; j++) {
                int val2 = array[j];
                if(val + val2 == sum) {
                    System.out.println(val +"+"+ val2 +"="+  sum);
                }
            }
        }
    }

    static void sortElements() {

        int[] array = {3,7,1,2,0,4,9,8,6,5};

        for (int i=0; i<array.length; i++) {

            for (int j=0; j<array.length-1; j++) {

                if(array[j]>array[j+1]) {
                    int t = array[j+1];
                    array[j+1]=array[j];
                    array[j]=t;
                }
            }
        }

        for(int i=0;i<array.length;i++) {
            System.out.print(array[i]);
        }
    }

    boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public int lengthOfLIS() {

//        300. Longest Increasing Subsequence.
//        Given an integer array nums, return the length of the longest strictly increasing subsequence.
//        Input: nums = [10,9,2,5,3,7,101,18] Output: 4
//        Input: nums = [0,1,0,3,2,3] Output: 4

        int[] nums = {10,9,2,5,3,7,101,18};
        int[] counts = new int[nums.length];
        Arrays.fill(counts, 1);

        for (int i=1; i<nums.length;++i) {

            for (int j=0; j<i;++j) {

                if(nums[i]>nums[j]) {
                    counts[i] = Math.max(counts[i], counts[j]+1);
                }
            }
        }

        return Arrays.stream(counts).max().getAsInt();
    }

    static void longestString() {

        String string = "axcvxyzabcdopz";
        int[] ints = string.chars().toArray();

        List<Integer> n = new ArrayList<>();
        Map<Integer, List<Integer>> map = new HashMap<>();

        for(int i=0; i<ints.length; i++) {

            if(i==ints.length-1) break;

            if(ints[i] == ints[i+1]-1) {
                if(!n.contains(ints[i])) {
                    n.add(ints[i]);
                }
                if(!n.contains(ints[i+1])) {
                    n.add(ints[i+1]);
                }
            } else {
                map.put(n.size(),n);
                n = new ArrayList<>();
            }
        }

        Integer max = map.keySet().stream().max(Comparator.reverseOrder()).get();

        map.get(max).forEach(v-> System.out.print(((char)v.intValue()) +" "));

        System.out.print(map.get(max));
    }


    void missingNumber() {

        int[] arr = {2,4,5,7};
        Arrays.sort(arr);
        for(int i=0; i<arr.length-1;i++) {

            if(arr[i]+1 != arr[i+1]) {
                System.out.println(arr[i]+1);
            }
        }
    }

    private void longestPreFix() {

        String[] strs =  {"flower","flow","flight"};
        java.util.Arrays.sort(strs);
        StringBuilder prefix = new StringBuilder();
        char[] a = strs[0].toCharArray();
        char[] b = strs[strs.length-1].toCharArray();

        for(int i=0;i<a.length;i++) {

            if(a[i] == b[i]){
                prefix.append(String.valueOf(a[i]));
            } else {
                break;
            }
        }

        System.out.println(prefix.toString());
    }

    void reverseString() {
        String string = "java";
        char ch[] = string.toCharArray();
        int left = 0;
        int right = ch.length-1;

        while (left<right) {

            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }

        for (int i=0; i< ch.length; i++) {
            System.out.print(ch[i]);
        }
    }

    public static void main(String[] args) {

        Algos algos = new Algos();
        algos.sumElements();
    }
}
