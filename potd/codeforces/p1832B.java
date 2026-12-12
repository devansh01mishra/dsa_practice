package dsa_practice.potd.codeforces;

import java.util.Scanner;
import java.util.Arrays;

public class p1832B {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int cases = sc.nextInt();
		for(int i = 0; i < cases; i++ ) {
			Solution sol = new Solution();
			sol.input(sc);
			sol.output();
		}
	}
}

class Solution {

	int n, k;
	int[] arr;

	public void input(Scanner sc) {
		this.n = sc.nextInt();
		this.k = sc.nextInt();
		this.arr = new int[n];
		for(int i = 0; i < n; i++) this.arr[i] = sc.nextInt();
	}

	private long solve(int n, int k, int[] arr) {
		Arrays.sort(arr);
		long[] nthsum = new long[n+1];
		for (int i = 0; i < n; i++) {
			nthsum[i+1] = nthsum[i] + arr[i];
		}
		long sum = 0;
		for (int i = 0; i <= k; i++) {
			sum = Math.max(sum, nthsum[n-i] - nthsum[2*(k-i)]);
		}
		return sum;
	}

	public void output() {
		System.out.println(solve(n, k, arr));
	}
}