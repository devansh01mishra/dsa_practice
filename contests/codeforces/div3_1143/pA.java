import java.io.*;
import java.util.*;

public class pA {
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

    public static void solve(FastReader in, FastWriter out) throws Exception {
        int t = in.nextInt();

        while (t-- > 0) {
            int a = in.nextInt(),
                d = in.nextInt(),
                l = in.nextInt(),
                r = in.nextInt(),
                k = in.nextInt();

            if (a >= l && a <= r) {
                a = r + 1;
            }

            for (int i = 0; i < k - 1; i++) {
                if (a + d >= l && a + d <= r) {
                    a = r + 1;
                } else {
                    a += d;
                }
            }
            
            out.println(a);
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}