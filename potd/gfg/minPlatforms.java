package dsa_practice.potd.gfg;

import java.util.Arrays;
import java.util.Scanner;

public class minPlatforms {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solution sol = new Solution();
        sol.input(sc);
        sol.output();
    }
}

class Solution {
    int[] arr, dept;

    public void input(Scanner sc) {
        int n = sc.nextInt();
        this.arr = new int[n];
        this.dept = new int[n];
        for(int i = 0; i < n; i++) this.arr[i] = sc.nextInt();
        for(int i = 0; i < n; i++) this.dept[i] = sc.nextInt();
    }

    private int solve(int[] arr, int[] dept){
        int n = arr.length;
        if (n == 0) return 0;
        Arrays.sort(arr);
        Arrays.sort(dept);
        int i = 0, j = 0, k = 0, p = 0;
        while (i < n) {
            if (arr[i] <= dept[j]) {
                k++;
                p = Math.max(p, k);
                i++;
            } else {
                k--;
                j++;
            }
        }
        return p;
    }

    public void output() {
        System.out.println(solve(arr, dept));
    }
}