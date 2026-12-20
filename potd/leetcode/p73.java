package dsa_practice.potd.leetcode;

import java.util.*;
import java.io.*;

class p73 {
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

    public static void setZeroes(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length;
        boolean doesTopRowHasZero = false, doesLeftColHasZero = false, topLeftHasZero = matrix[0][0] == 0;
        for(int j = 1; j < cols; j++) {
            if ( matrix[0][j] == 0 ) {
                doesTopRowHasZero = true;
                break;
            }
        }
        for(int i = 1; i < rows; i++) {
            if ( matrix[i][0] == 0 ) {
                doesLeftColHasZero = true;
                break;
            }
        }
        for(int i = 1; i < rows; i++) {
            for(int j = 1; j < cols; j++) {
                if ( matrix[i][j] == 0 ) {
                    matrix[0][j] = 0;
                    matrix[i][0] = 0;
                }
            }
        }
        for(int i = 1; i < rows; i++) {
            if ( matrix[i][0] == 0 ) {
                for(int j = 0; j < cols; j++) {
                    matrix[i][j] = 0;
                }
            }
        }
        for(int j = 1; j < cols; j++) {
            if ( matrix[0][j] == 0 ) {
                for(int i = 0; i < rows; i++) {
                    matrix[i][j] = 0;
                }
            }
        }
        if ( doesTopRowHasZero || topLeftHasZero ) {
            for(int j = 0; j < cols; j++) {
                matrix[0][j] = 0;
            }
        }
        if ( doesLeftColHasZero || topLeftHasZero ) {
            for(int i = 0; i < rows; i++) {
                matrix[i][0] = 0;
            }
        }
    }
    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();

        int n = in.nextInt();
        int m = in.nextInt();
        int[][] matrix = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                matrix[i][j] = in.nextInt();
            }
        }
        setZeroes(matrix); 
        for (int i = 0; i < n; i++) {
            out.println(Arrays.toString(matrix[i]));
        }      
        out.close();
    }
}