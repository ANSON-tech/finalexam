package problem2;

import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.IOException;


public class Ski {

    // Fast scanner (same as in Flood.java)
    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream is) {
            in = new BufferedInputStream(is);
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        Long nextLongOrNull() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) {
                    return null;
                }
            } while (c <= ' ');

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }

            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return sign * val * sign;
        }

        long nextLong() throws IOException {
            Long v = nextLongOrNull();
            if (v == null) {
                throw new IOException("No more input");
            }
            return v;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }

    static int m, n;
    static int[][] a;
    static int[][] memo;

    // 8 directions: (dx, dy)
    static final int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
    static final int[] dy = {-1,  0,  1,-1, 1,-1, 0, 1};

    // DFS with memoization to compute longest descending path from (x, y)
    static int dfs(int x, int y) {
        if (memo[x][y] != 0) {
            return memo[x][y];
        }

        int best = 1; // At least the cell itself
        int h = a[x][y];

        for (int k = 0; k < 8; k++) {
            int nx = x + dx[k];
            int ny = y + dy[k];
            if (nx < 0 || nx >= m || ny < 0 || ny >= n) {
                continue;
            }
            if (a[nx][ny] < h) {
                int candidate = 1 + dfs(nx, ny);
                if (candidate > best) {
                    best = candidate;
                }
            }
        }

        memo[x][y] = best;
        return best;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        Long mObj = fs.nextLongOrNull();
        if (mObj == null) {
            return;
        }
        m = mObj.intValue();
        n = fs.nextInt();

        a = new int[m][n];
        memo = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = fs.nextInt();
            }
        }

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int val = dfs(i, j);
                if (val > ans) {
                    ans = val;
                }
            }
        }

        System.out.println(ans-1);
    }
}
