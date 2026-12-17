package dsa_practice.potd.leetcode;

import java.util.*;
import java.io.*;

public class p347 {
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
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int k = in.nextInt();
            int[] nums = new int[n];
            for (int i = 0; i < nums.length; i++) nums[i] = in.nextInt();
            Solution sol = new Solution();
            int[] res = sol.topKFrequent(nums, k);
            out.println(Arrays.toString(res));
        }
        out.close();
    }
}

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = 0;
        Map<Integer, Integer> mp = new HashMap<>();
        for(int num: nums) mp.put(num, mp.getOrDefault(num, 0) + 1);
        int[][] freq = new int[mp.size()][2];
        for(int key: mp.keySet()) freq[n++] = new int[] {key, mp.get(key)};
        Arrays.sort(freq, (a, b) -> b[1] - a[1]);
        int[] topK = new int[k];
        for(int i = 0; i < k; i++) topK[i] = freq[i][0];
        return topK;
    }
}