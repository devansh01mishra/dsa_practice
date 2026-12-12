package dsa_practice.topicwise.binarySearch.gfg;

import java.util.Scanner;

public class nthRoot {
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
    int n, m;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.m = sc.nextInt();
    }

    private int solve(int n, int m) {
        int left = 1, right = m;
        while ( left <= right ) {
            int mid = left + (right - left) / 2;
            double power = Math.pow((double) mid, n);
            if ( power > m ) {
                right = mid - 1;
            } else if ( power < m ) {
                left = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public void output() {
        System.out.println(solve(n, m));
    }    
}