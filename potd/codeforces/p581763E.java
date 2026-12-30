package dsa_practice.potd.codeforces;

import java.io.*;
import java.util.*;

public class p581763E {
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
            int[] pos = new int[n];
            for (int i = 0; i < n; i++) pos[i] = in.nextInt();
            Arrays.sort(pos);
            int max = pos[n-1] - pos[0], min = 1, res = max;
            while (min <= max) {
                int mid = min + (max - min)/2, count = 1, i = 0, j = 1;    
                while (j < n) {
                    if (pos[j] - pos[i] <= mid) {
                        j++;
                    } else {
                        i = j;
                        j++;
                        count++;
                    }
                }            
                if (count > k) {
                    min = mid + 1;
                } else {
                    res = (mid / 2) + (mid % 2 == 0 ? 0 : 1);
                    max = mid - 1;
                }
            }
            out.println(res);
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}