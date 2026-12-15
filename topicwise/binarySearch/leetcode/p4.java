package dsa_practice.topicwise.binarySearch.leetcode;

import java.util.Scanner;

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for (int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output("Brute");
        }
    }
}

class Solution {
    int m, n;
    int[] nums1, nums2;

    public void input(Scanner sc) {
        this.m = sc.nextInt();
        this.n = sc.nextInt();
        this.nums1 = new int[m];
        this.nums2 = new int[n];
        for (int i = 0; i < m; i++)
            this.nums1[i] = sc.nextInt();
        for (int i = 0; i < n; i++)
            this.nums2[i] = sc.nextInt();
    }

    private double brute(int[] nums1, int[] nums2) {
        double res = 0;
        return res;
    }

    private double optimal(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length, k = (m + n) / 2 + (m + n) % 2, l = 0, h = k;
        while (l <= h) {
            int i = l + (h - l) / 2;
            if (nums1[i] <= nums2[n - i]) {
                l = i + 1;
            } else {
                h = i - 1;
            }
        }
        return -1;
    }

    public void output(String method) {
        double res = 0;
        if (method.equals("Brute")) {
            res = brute(nums1, nums2);
        } else if (method.equals("Optimal")) {
            res = optimal(nums1, nums2);
        }
        System.out.println(res);
    }
}