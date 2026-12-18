package dsa_practice.potd.leetcode;

import java.util.*;
import java.io.*;

public class p229 {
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

    public static List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int N1 = 0, N2 = -1, C1 = 0, C2 = 0, h = nums.length / 3;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == N1) {
                C1++;
            } else if (nums[i] == N2) {
                C2++;
            } else if (C1 == 0) {
                N1 = nums[i];
                C1 = 1;
            } else if (C2 == 0) {
                N2 = nums[i];
                C2 = 1;
            } else {
                C1--;
                C2--;
            }
        }
        C1 = 0;
        C2 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == N1) {
                C1++;
            }
            if (nums[i] == N2) {
                C2++;
            }
        }
        if (C1 > h) {
            list.add(N1);
        }
        if (C2 > h) {
            list.add(N2);
        }
        return list;
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < n; i++)
                nums[i] = in.nextInt();
            out.println(majorityElement(nums));
        }
        out.close();
    }
}
