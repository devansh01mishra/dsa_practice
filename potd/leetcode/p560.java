package dsa_practice.potd.leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class p560 {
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
    int n, k;
    int[] nums;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.k = sc.nextInt();
        this.nums = new int[n];
        for (int i = 0; i < n; i++)
            this.nums[i] = sc.nextInt();
    }

    private int brute(int[] nums, int k) {
        if (nums.length == 1) {
            return nums[0] == k ? 1 : 0;
        }
        int count = 0;
        for(int i = 0; i < nums.length; i++) {
            int sum = 0;
            for(int j = i; j < nums.length; j++) {
                sum += nums[j];
                if ( sum == k ) {
                    count++;
                } 
            }
        }
        return count;
    }
    
    private int optimal(int[] nums, int k) {
        if (nums.length == 1) {
            return nums[0] == k ? 1 : 0;
        }
        int count = 0;
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        for (int i = 0, s = 0; i < nums.length; i++) {
            s += nums[i];
            if ( mp.containsKey(s - k) ) {
                count += mp.get(s - k);
            }
            mp.put(s, mp.getOrDefault(s, 0) + 1);
        }
        return count;
    }

    public void output(String method) {
        int result = 0;

        if ( method.equals("Optimal") ) {
            result = optimal(nums, k);
        } else if ( method.equals("Brute") ) {
            result = brute(nums, k);
        }

        System.out.println(result);
    }
}