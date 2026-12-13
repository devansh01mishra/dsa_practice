package dsa_practice.potd.codeforces;

import java.util.Scanner;

public class p1828B {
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
    int[] perm;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.perm = new int[n];
        for (int i = 0; i < n; i++)
            this.perm[i] = sc.nextInt();
    }

    private int solve(int n, int[] perm) {
        int res = 0;
        for (int i = 0; i < n; i++) {
            int dis = Math.abs(perm[i] - i - 1);
            if (dis == 0) {
                continue;
            }
            int max = Math.max(res, dis), min = Math.min(res, dis);
            while (max != 0) {
                int temp = min % max;
                min = max;
                max = temp;
            }
            res = min;
        }
        return res;
    }

    public void output() {
        System.out.println(solve(n, perm));
    }
}
