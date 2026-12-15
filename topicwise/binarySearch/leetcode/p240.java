package dsa_practice.topicwise.binarySearch.leetcode;

import java.util.Scanner;

public class p240 {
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
    int m, n, t;
    int[][] matrix;
    
    public void input(Scanner sc) {
        this.m = sc.nextInt();
        this.n = sc.nextInt();
        this.t = sc.nextInt();
        this.matrix = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                this.matrix[i][j] = sc.nextInt();
            }
        }
    }

    private boolean brute(int[][] matrix, int t) {
        for (int i = 0; i < matrix.length; i++) {
            if (t > matrix[i][0] && t > matrix[i][matrix[0].length - 1]) {
                continue;
            }
            int f = 0, l = matrix[0].length - 1;
            while (f <= l) {
                int m = f + (l - f) / 2;
                if (t > matrix[i][m]) {
                    f = m + 1;
                } else if ( t < matrix[i][m] ) {
                    l = m - 1;
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean optimal(int[][] matrix, int t) {
        int r = 0, c = matrix[0].length - 1;
        while (r < matrix.length && c >= 0) {
            if (matrix[r][c] < t) {
                r++;
            } else if (matrix[r][c] > t) {
                c--;
            } else {
                return true;
            }
        }
        return false;
    }

    public void output(String method) {
        boolean res = false;
        if ( method == "Brute" ) {
            res = brute(matrix, t);
        } else if ( method == "Optimal" ) {
            res = optimal(matrix, t);
        }
        System.out.println(res);
    }
}