package dsa_practice.topicwise.sorting;

import java.io.*;
import java.util.*;

public class MergeSort {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;
        FastReader() { br = new BufferedReader(new InputStreamReader(System.in)); }
        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try { st = new StringTokenizer(br.readLine()); }
                catch (IOException e) { e.printStackTrace(); }
            }
            return st.nextToken();
        }
        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
        String nextLine() {
            String str = "";
            try { str = br.readLine(); }
            catch (IOException e) { e.printStackTrace(); }
            return str;
        }
    }

    static class FastWriter {
        BufferedWriter bw;
        FastWriter() { bw = new BufferedWriter(new OutputStreamWriter(System.out)); }
        void print(Object obj) throws IOException { bw.append(String.valueOf(obj)); }
        void println(Object obj) throws IOException { print(obj); bw.append("\n"); }
        void close() throws IOException { bw.flush(); bw.close(); }
    }

    public static int[] mergeSort(int[] nums) {
        if (nums.length <= 1) return nums;
        int middle = nums.length / 2;
        int[] left = new int[middle], right = new int[nums.length - middle];
        for (int i = 0; i < nums.length; i++) {
            if (i < middle) left[i] = nums[i];
            else right[i - middle] = nums[i];
        }
        left = mergeSort(left);
        right = mergeSort(right);
        return merge(left, right);
    }

    public static int[] merge(int[] left, int[] right) {
        int[] merged = new int[left.length + right.length];
        for (int i = 0, j = 0, k = 0; i < merged.length; i++) {
            if (k == right.length) merged[i] = left[j++];
            else if (j == left.length) merged[i] = right[k++];
            else if (left[j] <= right[k]) merged[i] = left[j++];
            else merged[i] = right[k++];
        }
        return merged;
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();

        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = in.nextInt();
            int[] res = mergeSort(nums);
            out.println(Arrays.toString(res));
        }

        out.close();
    }
}