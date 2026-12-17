package dsa_practice.topicwise.binarySearch.leetcode;

import java.util.Scanner;

public class p4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for (int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output("Optimal");
        }
    }
}

class Solution {
    int[] nums1, nums2;

    public void input(Scanner sc) {
        int m = sc.nextInt();
        int n = sc.nextInt();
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
        if (nums1.length > nums2.length) {
            int[] temp = nums2;
            nums2 = nums1;
            nums1 = temp;
        }

        if (nums1.length == 0) {
            if (nums2.length % 2 == 0) {
                return (nums2[nums2.length / 2 - 1] + nums2[nums2.length / 2]) / 2.0;
            } else {
                return nums2[nums2.length / 2];
            }
        }

        int total = nums1.length + nums2.length, half = total / 2, min = 0, max = nums1.length - 1;
        
        while (min <= max) {
            int mid = Math.floorDiv(max + min, 2), dim = half - mid - 2; 
            
            int LN1 = mid < 0 ? Integer.MIN_VALUE : nums1[mid],
                RN1 = mid >= nums1.length - 1 ? Integer.MAX_VALUE : nums1[mid + 1],
                LN2 = dim < 0 ? Integer.MIN_VALUE : nums2[dim],
                RN2 = dim >= nums2.length - 1 ? Integer.MAX_VALUE : nums2[dim + 1];
            
            if (LN1 <= RN2 && LN2 <= RN1) { 
                int lMax = Math.max(LN1, LN2),
                    rMin = Math.min(RN1, RN2);
                if (total % 2 == 0) {
                    return (lMax + rMin) / 2.0;
                } else {
                    return rMin;
                }
            } else if ( LN1 > RN2 ) {
                max = mid - 1;
            } else if ( LN2 > RN1 ) {
                min = mid + 1;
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