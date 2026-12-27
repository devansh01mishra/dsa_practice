package dsa_practice.potd.gfg;

import java.io.*;
import java.util.*;

public class rotationCount {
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

    public static void solve(FastReader in, FastWriter out) throws Exception {
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++) nums[i] = in.nextInt();
            int l = 0, r = nums.length - 1; 
            while (l <= r) {
                int m = l + (r - l) / 2;
                if (nums[l] > nums[r]) {
                    if (nums[m] > nums[r]) {
                        l = m + 1;
                    } else {
                        l++;
                    }
                } else if (nums[r] > nums[l]) {
                    if (nums[m] > nums[l]) {
                        r = m - 1;
                    } else {
                        r--;
                    }
                }
                else break;
            }
            out.println(l);
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}