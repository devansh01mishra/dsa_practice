package dsa_practice.potd.codeforces;

import java.util.Scanner;

public class p1669F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for (int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output();
        }
    }
}

class Solution {
    int n;
    int[] weights;
    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.weights = new int[n];
        for (int i = 0; i < n; i++) this.weights[i] = sc.nextInt(); 
    }
    private int solve(int n, int[] weights) {
        int curr = 0, left = 0, right = 0;
        long leftW = 0, rightW = 0;
        while (left + right <= n) {
            if (leftW > rightW) {
                rightW += weights[n - right++ - 1];
            } else if (leftW < rightW) {
                leftW += weights[left++];
            } else {
                curr = left + right;
                leftW += weights[left++];
                rightW += weights[n - right++ - 1];
            }
        }
        return curr;
    }
    public void output() {
        System.out.println(solve(n, weights));
    }
}