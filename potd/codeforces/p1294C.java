package dsa_practice.potd.codeforces;

import java.io.*;
import java.util.*;

public class p1294C {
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
            int n = in.nextInt(), a = 0, b = 0;
            for(int i = 2; i*i < n; i++) {
                if (n % i == 0) {
                    a = i;
                    n /= i;
                    break;
                }
            }
            for(int i = a + 1; i*i < n; i++) {
                if (n % i == 0) {
                    b = i;
                    n /= i;
                    break;
                }
            }
            if (n == 0 || n == 1 || n == a || n == b || a == 0 || b == 0) {
                out.println("NO");
            } else {
                out.println("YES");
                out.println(a + " " + n + " " + b);
            }                       
        }

        out.close();
    }
}
