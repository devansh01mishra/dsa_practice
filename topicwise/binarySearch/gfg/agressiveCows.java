package dsa_practice.topicwise.binarySearch.gfg;

import java.util.Arrays;
import java.util.Scanner;

public class agressiveCows {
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
    int[] distances;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.k = sc.nextInt();
        this.distances = new int[n];
        for (int i = 0; i < n; i++) this.distances[i] = sc.nextInt();
    }

    private int solve(int[] distances, int k) {
        Arrays.sort(distances);
        int min = 0, max = distances[distances.length - 1] - distances[0];
        while (min <= max) {
            int mid = min + (max - min)/2, last = -1, count = 1;
            for (int dis : distances) {
                if (last == -1) {
                    last = dis;
                    continue;
                } 
                if ( dis - last >= mid ) {
                    count++;
                    if (count == k) {
                        break;
                    } 
                    last = dis;
                }
            }
            if( count < k ) {
                max = mid - 1;
            } else {
                min = mid + 1;
            }
        }
        return max;
    }

    public void output() {
        System.out.println(solve(distances, k));
    }
}