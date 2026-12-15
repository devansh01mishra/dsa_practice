package dsa_practice.potd.leetcode;

import java.util.Arrays;
import java.util.Scanner;

public class p2657 {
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
    int[] A, B;

    public void input(Scanner sc) {
        int n = sc.nextInt();
        this.A = new int[n];
        this.B = new int[n];
        for (int i = 0; i < n; i++) this.A[i] = sc.nextInt();
        for (int i = 0; i < n; i++) this.B[i] = sc.nextInt();
    }

    private int[] solve(int[] A, int[] B) {
        int n = A.length;
        int[] res = new int[n], freq = new int[n];
        for(int i = 0; i < n; i++) {
            freq[A[i]-1]++;
            freq[B[i]-1]++;
            res[i] = i > 0 ? res[i-1] : 0;
            if (A[i] == B[i]) {
                res[i]++;
            } else {
                if ( freq[A[i] - 1] == 2 ) {
                    res[i]++;
                }
                if ( freq[B[i] - 1] == 2 ) {
                    res[i]++;
                }
            }
        }
        return res;
    }
    public void output() {
        System.out.println(Arrays.toString(solve(A, B)));
    }
}