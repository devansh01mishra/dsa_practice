package dsa_practice.potd.codeforces;

import java.io.*;
import java.util.*;

public class p1791D {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreTokens()) {
                try {
                    st = new StringTokenizer(br.readLine());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return st.nextToken();
        }

        int nextInt() {
            return Integer.parseInt(next());
        }

        long nextLong() {
            return Long.parseLong(next());
        }

        String nextLine() {
            String str = "";
            try {
                str = br.readLine();
            } catch (IOException e) {
                e.printStackTrace();
            }
            return str;
        }
    }

    static class FastWriter {
        BufferedWriter bw;

        FastWriter() {
            bw = new BufferedWriter(new OutputStreamWriter(System.out));
        }

        void print(Object obj) throws IOException {
            bw.append(String.valueOf(obj));
        }

        void println(Object obj) throws IOException {
            print(obj);
            bw.append("\n");
        }

        void close() throws IOException {
            bw.flush();
            bw.close();
        }
    }

    public static int brute(int l, String s) {
        int res = 0, left = 0, right = 0;
        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            if (freq[c - 'a'] == 0) right++;
            freq[c - 'a']++;
        }
        boolean[] seen = new boolean[26];
        for (char c : s.toCharArray()) {
            if (freq[c - 'a']-- > 0) {
                if(!seen[c - 'a']) {
                    seen[c - 'a'] = true;
                    left++;
                }
                if (freq[c - 'a'] == 0) {
                    right--;
                }
            }
            res = Math.max(res, left + right);
        };
        return res;
    }
 
    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        int t = Integer.parseInt(in.nextLine());
        while (t-- > 0) {
            int l = Integer.parseInt(in.nextLine());
            String s = in.nextLine();
            out.println(brute(l, s));
        }
        out.close();
    }
}
