package dsa_practice.potd.cses;

import java.io.*;
import java.util.*;

public class factoryMachines {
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
        int n = in.nextInt(); 
        int t = in.nextInt();
        int[] times = new int[n];
        
        long l = 1, r = 0;
        for(int i = 0; i < n; i++) {
            times[i] = in.nextInt();
            l = Math.max(l, times[i]);
            r += times[i];
        }
        
        while (l <= r) {
            long m = l + (r - l)/2, p = 0;
            for(int k: times) {
                p += m / k;
            } if ( p > t ) {
                r = m - 1;
            } else {
                l = m + 1;
            }
        }
        
        out.println(r);
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}