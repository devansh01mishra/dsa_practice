package dsa_practice.topicwise.arrays.gfg;

import java.util.ArrayList;
import java.util.Scanner;

public class missingRepeat {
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
    int[] arr;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.arr = new int[n];
        for (int i = 0; i < n; i++) this.arr[i] = sc.nextInt();
    }

    private ArrayList<Integer> solve(int[] arr) {
        int sum = 0, sumSquares = 0, n = arr.length;
        for(int num: arr) {
            sum += num;
            sumSquares += num*num;
        }
        int rSm = n*(n+1)/2 - sum, rAm = (n*(n+1)*(2*n+1)/6 - sumSquares)/rSm;
        ArrayList<Integer> list = new ArrayList<>();
        list.add((rAm + rSm)/2);
        list.add((rAm - rSm)/2);
        return list;
    }

    public void output() {
        System.out.println(solve(arr));
    }
}
