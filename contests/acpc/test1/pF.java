package dsa_practice.contests.acpc.test1;

import java.io.*;
import java.util.*;

public class pF {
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
        int t = Integer.parseInt(in.nextLine());
        while (t-- > 0) {
            String[] indexes = in.nextLine().split("\\ ");
            String s = in.nextLine();
            int n = Integer.parseInt(indexes[0]);
            int k = Integer.parseInt(indexes[1]);
            
            int[] freq = new int[26];
            
            for(char ch: s.toCharArray()) {
                freq[ch - 'a']++;
            }

            int res = n;

            for(int f: freq) {
                if (f == 0) continue; 
                if (freq['d'-'a'] != 0 && (freq['d'-'a'] < f || freq['d'-'a'] > f + k)) continue;
                
                int min = 0;
                for(int v: freq) {
                    if (v == 0) continue;
                    else if (v < f) min += v;
                    else if (v > f + k) min += v - (f+k);
                }

                res = Math.min(res, min);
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