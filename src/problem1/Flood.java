package problem1;

import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.PriorityQueue;
import java.util.Comparator;


public class Flood {

    // Fast scanner for large inputs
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

    // Crack information
    static class Crack {
        int time;    // appearance time
        long size;   // initial size
        long key;    // size - time, used for priority

        Crack(int time, long size) {
            this.time = time;
            this.size = size;
            this.key = size - (long) time;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);

        // Try to read n; if there is no input, just exit
        Long nObj = fs.nextLongOrNull();
        if (nObj == null) {
            return;
        }
        int n = nObj.intValue();

        long threshold = fs.nextLong();
        long drain = fs.nextLong();

        Crack[] cracks = new Crack[n];
        for (int i = 0; i < n; i++) {
            int t = fs.nextInt();
            long s = fs.nextLong();
            cracks[i] = new Crack(t, s);
        }

        // Max-heap ordered by key = size - time
        PriorityQueue<Crack> pq = new PriorityQueue<>(new Comparator<Crack>() {
            @Override
            public int compare(Crack a, Crack b) {
                return Long.compare(b.key, a.key); // descending
            }
        });

        long sumInitial = 0L;  // sum of initial sizes of unfixed cracks
        long sumAppear  = 0L;  // sum of appearance times of unfixed cracks
        long count      = 0L;  // number of unfixed cracks

        long water = 0L;       // current floodwater
        long maxWater = 0L;    // maximum floodwater ever seen

        boolean flooded = false;
        long floodTime = -1L;
        long waterAtFlood = 0L;

        int idx = 0;
        long currentTime = (n > 0) ? cracks[0].time : 0L;

        while (true) {
            // If no more future cracks and no active cracks, we are done
            if (idx >= n && pq.isEmpty()) {
                break;
            }

            // If there are no active cracks but there are future cracks,
            // we can jump directly to the next appearance time.
            if (pq.isEmpty() && idx < n && currentTime < cracks[idx].time) {
                currentTime = cracks[idx].time;
            }

            // Add all new cracks that appear at currentTime
            while (idx < n && cracks[idx].time == currentTime) {
                Crack c = cracks[idx++];
                pq.add(c);
                sumInitial += c.size;
                sumAppear += c.time;
                count++;
            }

            // Fix one crack (the most dangerous one) if any
            if (!pq.isEmpty()) {
                Crack fix = pq.poll();
                sumInitial -= fix.size;
                sumAppear -= fix.time;
                count--;
            }

            // Compute total size of unfixed cracks at currentTime
            long totalSize = sumInitial + count * currentTime - sumAppear;
            if (totalSize < 0) {
                totalSize = 0;
            }

            // Update water level
            water += totalSize;
            water -= drain;
            if (water < 0) {
                water = 0;
            }

            if (water > maxWater) {
                maxWater = water;
            }

            // Check for flood
            if (water >= threshold) {
                flooded = true;
                floodTime = currentTime;
                waterAtFlood = water;
                break;
            }

            // Next time unit
            currentTime++;
        }

        if (flooded) {
            System.out.println("FLOOD");
            System.out.println(floodTime);
            System.out.println(waterAtFlood);
        } else {
            System.out.println("SAFE");
            System.out.println(maxWater);
        }
    }
}
