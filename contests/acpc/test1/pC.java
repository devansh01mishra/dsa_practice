package dsa_practice.contests.acpc.test1;

import java.io.*;
import java.util.*;

public class pC {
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

    public static int[][] solve(int[][] windows, int[] newWindow) {
        
        List<int[]> list = new ArrayList<>();
        int i = 0;

        while (i < windows.length) {
            int[] window = windows[i];
            if ( window[1] >= newWindow[0] ) {
                newWindow[0] = Math.min(newWindow[0], window[0]);
                break;
            }
            list.add(window);
            i++;
        } 
        
        while (i < windows.length) {
            int[] window = windows[i];
            if ( newWindow[1] < window[0] ) break;
            newWindow[1] = Math.max(newWindow[1], window[1]);
            i++;
        }

        list.add(newWindow);

        while (i < windows.length) list.add(windows[i++]);

        int[][] result = new int[list.size()][2];

        for (int j = 0; j < result.length; j++) result[j] = list.get(j);

        return result;
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt();
            int[][] windows = new int[n][2];
            for (int i = 0; i < n; i++) {
                windows[i][0] = in.nextInt();
                windows[i][1] = in.nextInt();
            }

            int[] newWindow = new int[2];
            
            newWindow[0] = in.nextInt();
            newWindow[1] = in.nextInt();

            int[][] result = solve(windows, newWindow);

            out.println(result.length);
            for(int[] window: result) out.println(window[0] + " " + window[1]);
        }
        out.close();
    }
}