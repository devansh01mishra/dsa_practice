package dsa_practice.topicwise.binarySearch.gfg;

import java.util.Scanner;

public class paintersPartition {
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
    int n, k;
    int[] lengths;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.k = sc.nextInt();
        this.lengths = new int[n];
        for (int i = 0; i < n; i++) this.lengths[i] = sc.nextInt();
    }

    private int solve(int[] lengths, int k) {
        int max = 0, min = 0;
        for(int len: lengths) {
            max += len;
            min = Math.max(min, len);
        }
        while (min <= max) {
            int mid = min + (max - min)/2, count = 1, time = 0;
            for(int len: lengths) {
                time += len;
                if (time > mid) {
                    count++;
                    time = len;
                }
            }
            if (count > k) {
                min = mid + 1;
            } else {
                max = mid - 1;
            }
        }
        return min;
    }

    public void output() {
        System.out.println(solve(lengths, k));
    }
}

/*

3
5 3
5 10 30 20 15
4 2
10 20 30 40
4 1
100 200 300 400


*/ 