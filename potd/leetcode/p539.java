package dsa_practice.potd.leetcode;

import java.io.*;
import java.util.*;

public class p539 {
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

    static class Brute {

        int findMinDifference(List<String> timePoints) {
            timePoints.sort((a, b) -> {
                int A = inMinutes(a),
                        B = inMinutes(b);
                return A < B ? -1 : 1;
            });
            int min = diff(timePoints, 0, 1), n = timePoints.size();
            for (int i = 1; i < n - 1; i++) {
                int curr = Math.min(diff(timePoints, i - 1, i), diff(timePoints, i, i + 1));
                min = Math.min(min, curr);
            }
            min = Math.min(min, diff(timePoints, 0, n - 1));
            return min;
        }

        int diff(List<String> timePoints, int i, int j) {
            String a = timePoints.get(i),
                    b = timePoints.get(j);
            int A = inMinutes(a),
                    B = inMinutes(b);
            int onRight = Math.abs(B - A),
                    onLeft = Math.abs(60 * 24 + A - B);
            return Math.min(onRight, onLeft);
        }

        int inMinutes(String s) {
            String[] s_split = s.split(":");
            int HH = Integer.parseInt(s_split[0]),
                    MM = Integer.parseInt(s_split[1]);
            return 60 * HH + MM;
        }

    }

    static class Better {

        int findMinDifference(List<String> timePoints) {
            int n = timePoints.size(), k = 0;
            int[] times = new int[n];
            for (String time : timePoints) {
                int HH = Integer.parseInt(time.substring(0, 2)),
                        MM = Integer.parseInt(time.substring(3, 5));
                times[k++] = 60 * HH + MM;
            }
            Arrays.sort(times);
            int ans = Integer.MAX_VALUE;
            for (int i = 1; i < n; i++) {
                ans = Math.min(ans, times[i] - times[i - 1]);
            }
            ans = Math.min(ans, 60 * 24 + times[0] - times[n - 1]);
            return ans;
        }

    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        int t = in.nextInt();
        while (t-- > 0) {
            int size = in.nextInt();
            List<String> timePoints = new ArrayList<>();
            while (size-- > 0)
                timePoints.add(in.nextLine());
            Brute br = new Brute();
            br.findMinDifference(timePoints);
        }
        out.close();
    }
}