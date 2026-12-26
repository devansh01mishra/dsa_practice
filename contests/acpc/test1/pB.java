package dsa_practice.contests.acpc.test1;

import java.io.*;
import java.util.*;

public class pB {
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

    public static void solve(FastReader in, FastWriter out ) throws Exception {
        String a = in.nextLine(), b = in.nextLine();
        int bands = Math.max(getBands(a), getBands(b));
        int[] aSig = getSignature(a, bands), bSig = getSignature(b, bands);
        boolean notDone = true;
        for (int i = 0; i < bands; i++) {
            if (aSig[i] < bSig[i]) {
                out.println("-1");
                notDone = false;
                break;
            } else if (aSig[i] > bSig[i]) {
                out.println("1");
                notDone = false;
                break;
            }
        }
        if (notDone) out.println("0");
    }

    public static int[] getSignature(String a, int n) {
        String[] aSplit = a.split("\\.");
        int[] aSig = new int[n];
        for (int i = 0; i < aSplit.length; i++) aSig[i] = Integer.parseInt(aSplit[i]);
        return aSig;
    }

    public static int getBands(String a) {
        int count = 0;
        for (char ch: a.toCharArray()) if (ch == '.') count++;
        return count + 1;
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}