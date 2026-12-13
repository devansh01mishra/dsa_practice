package dsa_practice.potd.codeforces;

import java.util.Scanner;

public class p17A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solution sol = new Solution();
        sol.input(sc);
        sol.output();
    }
}

class Solution {
    int n, k;

    public void input(Scanner sc) {
        this.n = sc.nextInt();
        this.k = sc.nextInt();
    }

    private String solve(int n, int k) {
        if (n <= k) {
            return "NO";
        }

        char[] nums = new char[n + 1];

        for (int i = 0; i <= n; i++) {
            nums[i] = 'T';
        } 
        
        for (int i = 2; i <= n; i++) {
            if (nums[i] == 'T') {
                for (int j = 2 * i; j <= n; j += i) {
                    nums[j] = 'F';
                }
            }
        } 
        
        for (int i = 2, j = 0; i <= n; i++) {
            if (j == 0) {
                j = i;
                continue;
            } if (nums[i] == 'T' && i != j) {
                if (i + j + 1 <= n && nums[i + j + 1] == 'T') {
                    k--;
                }
                j = i;
            } if (k == 0 || i + j + 1 > n) {
                break;
            }
        }

        if (k != 0) {
            return "NO";
        }

        return "YES";
    }

    public void output() {
        System.out.println(solve(n, k));
    }
}