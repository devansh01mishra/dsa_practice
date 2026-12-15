package dsa_practice.potd.leetcode;

import java.util.Scanner;

public class p791 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output();
        }
    }
}

class Solution {
    String order, s;
    public void input(Scanner sc) {
        this.order = sc.nextLine();
        this.s = sc.nextLine();
    }
    private String solve(String order, String s) {
        int[] freq = new int[26];
        for(int i = 0; i < order.length(); i++) {
            freq[order.charAt(i) - 'a']++;
        }
        StringBuilder sbB = new StringBuilder("");
        for(int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 0) {
                sbB.append(s.charAt(i));
            } else {
                freq[s.charAt(i) - 'a']++;
            }
        }
        StringBuilder sbA = new StringBuilder("");
        for(int i = 0; i < order.length(); i++) {
            while (freq[order.charAt(i) - 'a']-- > 1) {
                sbA.append(order.charAt(i));
            }
        }
        
        return sbA.toString() + sbB.toString();
    }
    public void output() {
        System.out.println(solve(order, s));
    }
}