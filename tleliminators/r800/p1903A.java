package dsa_practice.tleliminators.r800;

import java.io.*;
import java.util.*;

public class p1903A {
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
        void test(Object obj) throws IOException { if(System.getProperty("ONLINE_JUDGE") == null) bw.append(String.valueOf(obj)); }
        void testln(Object obj) throws IOException { if(System.getProperty("ONLINE_JUDGE") == null) { print(obj); bw.append("\n");}}
        void close() throws IOException { bw.flush(); bw.close(); }
    }

    public static void solve(FastReader in, FastWriter out) throws Exception {
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt(), k = in.nextInt();
            int[] nums = new int[n];
            for(int i = 0; i < n; i++) nums[i] = in.nextInt();
            boolean sorted = true;
            for(int i = 1; i < n; i++) {
                if (nums[i-1] > nums[i] ) {
                    sorted = false;
                    break;
                }
            }
            if (sorted || k > 1) {
                out.println("YES");
            } else {
                out.println("NO");
            }
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}