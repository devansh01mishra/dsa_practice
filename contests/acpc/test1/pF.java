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

    public static int solve(int n, int k, String s) {
        int[] freq = new int[26];
        int count = 0;
        for(char ch: s.toCharArray()) {
            if (freq[ch - 'a'] == 0) count++; 
            freq[ch - 'a']++;
        }
        int freqOfD = freq['d' - 'a'];
        if ( freqOfD != 0) {
            int min = 0;
            for (int i: freq) {
                if (i < freqOfD) min += i;
                else if (i > freqOfD + k) min += i - (freqOfD + k);
            }
            return min;
        }
        int min = 0, avg = n / count;
        for (int i: freq) {
            if (i < avg) min += i;
            else if (i > avg + k) min += i - (avg + k);
        }
        return min;
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();

        int t = Integer.parseInt(in.nextLine());
        while (t-- > 0) {
            String[] indexes = in.nextLine().split("\\ ");
            String s = in.nextLine();
            int n = Integer.parseInt(indexes[0]);
            int k = Integer.parseInt(indexes[1]);
            out.println(solve(n, k, s));
        }

        out.close();
    }
}