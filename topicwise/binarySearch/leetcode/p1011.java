package dsa_practice.topicwise.binarySearch.leetcode;
import java.util.Scanner;

public class p1011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cases = sc.nextInt();
        for(int i = 0; i < cases; i++) {
            Solution sol = new Solution();
            sol.input(sc);
            sol.output("Optimal");
        }
    }
}

class Solution {
    
    int size;
    int[] weights;
    int days;

    public void input(Scanner sc) {
        this.size = sc.nextInt();
        this.days = sc.nextInt();
        this.weights = new int[size];
        for(int i = 0; i < size; i++) this.weights[i] = sc.nextInt();
    }

    private int brute(int[] weights, int days) {
        
        return 0;
    }

    private int optimal(int[] weights, int days) {
        int max = 0, min = 0;
        for(int weight : weights) {
            max += weight;
            min = Math.max(min, weight);
        }
        while ( min <= max ) {
            int mid = min + (max - min)/2, currDays = 1, currWeight = 0;
            for(int weight: weights) {
                currWeight += weight;
                if ( currWeight > mid) {
                    currDays += 1;
                    currWeight = weight;
                }
            }
            if ( currDays > days ) {
                min = mid + 1;
            } else if ( currDays <= days ) {
                max = mid - 1;
            }
        }
        return min;
    }

    public void output(String method) {
        int result = 0;
        if (method == "Optimal") {
            result = optimal(weights, days);
        } else if (method == "Brute") {
            result = brute(weights, days);
        }
        System.out.println(result);
    }
}