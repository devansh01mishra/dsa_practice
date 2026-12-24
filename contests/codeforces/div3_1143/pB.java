import java.io.*;
import java.util.*;

public class pB {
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

    public static int countHashes(String A) {
        int hashes = 0;
        for (char ch : A.toCharArray())
            if (ch == '#')
                hashes++;
        return hashes;
    }

    public static boolean onTop(String A, String B, int cols) {
        for(int i = 0; i < cols; i++) {
            if (A.charAt(i) == '.' && B.charAt(i) == '#') {
                return false;
            }
        }
        return true;
    }

    public static void solve(FastReader in, FastWriter out) throws Exception {
        int t = in.nextInt();
        while (t-- > 0) {
            int n = in.nextInt(), m = in.nextInt(), j = 1;
            String[] layers = new String[n];
            for (int i = 0; i < n; i++) layers[i] = in.nextLine();
            Arrays.sort(layers, (A, B) -> countHashes(B) - countHashes(A));
            while (j < layers.length && onTop(layers[j-1], layers[j], m)) j++;
            if (j == n) out.println("YES");
            else out.println("NO");
        }
    }

    public static void main(String[] args) throws Exception {
        FastReader in = new FastReader();
        FastWriter out = new FastWriter();
        solve(in, out);
        out.close();
    }
}