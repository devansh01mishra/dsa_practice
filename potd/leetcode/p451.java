package dsa_practice.potd.leetcode;

import java.util.*;
import java.io.*;

public class p451 {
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
 
    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        int t = Integer.parseInt(in.nextLine());
        while (t-- > 0) {
            String s = in.nextLine();
            Solution sol = new Solution();
            String res = sol.frequencySort(s);
            out.println(res);
        }
        out.close();
    }
}

class Solution {
    public String frequencySort(String s) {
        int[][] freq = new int[10 + 26 + 26][2];
        for(char c: s.toCharArray()) {
            if ( c - '0' <= 10 ) {
                freq[c - '0'][0] = (int) c;
                freq[c - '0'][1]++;
            } else if ( c - 'A' <= 26 ) {
                freq[c - 'A' + 10][0] = (int) c;
                freq[c - 'A' + 10][1]++;
            } else if ( c - 'a' <= 26 ) {
                freq[c - 'a' + 10 + 26][0] = (int) c;
                freq[c - 'a' + 10 + 26][1]++;
            }
        }
        Arrays.sort(freq, (a, b) -> {
            return a[1] < b[1] ? -1: 1;
        });
        StringBuilder sb = new StringBuilder("");
        for(int[] arr: freq) {
            if ( arr[1] != 0 ) {
                while(arr[1]-- > 0) sb.append((char) arr[0]);
            } 
        }
        return sb.reverse().toString();
    }
}