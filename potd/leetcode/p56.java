package dsa_practice.potd.leetcode;

import java.util.*;
import java.io.*;

public class p56 {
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

    
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (left, right) -> left[0] - right[0]);   
        List<int[]> list = new ArrayList<>();
        list.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            int[] prev = list.removeLast(), curr = intervals[i];
            if (prev[1] >= curr[0]) {
                prev[1] = Math.max(curr[1], prev[1]);
                list.add(prev);
            } else {
                list.add(prev);
                list.add(curr);
            }
        }
        int index = 0;
        int[][] result = new int[list.size()][2];
        for(int[] interval: list) result[index++] = interval;
        return result;
    }
 
    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        int t = in.nextInt();
        while (t-- > 0) {
            // write your code here
        }
        out.close();
    }
}
