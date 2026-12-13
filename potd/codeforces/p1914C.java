package dsa_practice.potd.codeforces;

import java.util.Scanner;

public class p1914C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for(int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output();
        }
    }
}

class Solution {
    int n, k;
    int[] aS, bS;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.k = sc.nextInt();
        this.aS = new int[n];
        this.bS = new int[n];
        for (int i = 0; i < n; i++) this.aS[i] = sc.nextInt();
        for (int i = 0; i < n; i++) this.bS[i] = sc.nextInt();
    }

    private int solve(int n, int k, int[] aS, int[] bS) {
        int sum = 0, max = 0, bMax = 0, prev = 0;
        for (int i = 0, mv = 0; i < n && mv < k; i++, mv++) {
            sum += aS[i];
            bMax = Math.max(bS[i], bMax);
            prev = sum + (k - 1 - mv) * bMax;
            max = Math.max(max, prev);
        }
        return max;
    }

    public void output() {
        System.out.println(solve(n, k, aS, bS));
    }
}
