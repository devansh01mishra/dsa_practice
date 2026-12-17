package dsa_practice.contests.codeforces;

import java.util.Scanner;

public class p2295C {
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
    int n, x;
    long[] arr;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.x = sc.nextInt();
        this.arr = new long[n];
        for (int i = 0; i < n; i++)
            this.arr[i] = sc.nextLong();
    }

    private String solve(int n, int x, long[] arr) {
        StringBuilder sb = new StringBuilder("-");
        char j = '-';
        for (int i = 1; i < n; i++) {
            long a = arr[i - 1], b = arr[i];

            if (j == '+') {
                a += x;
            } else if (j == '*') {
                a *= x;
            }
            
            if (x == 0 || x == 1 || b == 0 || b == 1) {
                if (a <= b) {
                    sb.append("-");
                    j = '-';
                } else if (a <= b * x) {
                    sb.append("*");
                    j = '*';
                } else if (a <= b + x) {
                    sb.append("+");
                    j = '+';
                } else {
                    break;
                }
            } else {
                if (a <= b) {
                    sb.append("-");
                    j = '-';
                } else if (a <= b + x) {
                    sb.append("+");
                    j = '+';
                } else if (a <= b * x) {
                    sb.append("*");
                    j = '*';
                } else {
                    break;
                }
            }
        }
        return sb.length() != n ? "-1" : sb.toString();
    }

    public void output() {
        System.out.println(solve(n, x, arr));
    }
}
