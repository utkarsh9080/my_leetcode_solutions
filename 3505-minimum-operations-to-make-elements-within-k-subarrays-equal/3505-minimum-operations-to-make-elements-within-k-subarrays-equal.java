// class Solution {
//     public long minOperations(int[] nums, int x, int k) {
//         int n = nums.length;
//         int m = n - x + 1;
//         long[] cost = new long[m];
//         for (int i = 0; i < m; i++) {
//             int[] a = Arrays.copyOfRange(nums, i, i + x);
//             Arrays.sort(a);
//             long median = a[x / 2];
//             long sum = 0;
//             for (int v : a)
//                 sum += Math.abs((long) v - median);
//             cost[i] = sum;
//         }
//         long INF = Long.MAX_VALUE / 4;
//         long[][] dp = new long[k + 1][n + 1];
//         for (int i = 0; i <= k; i++)
//             Arrays.fill(dp[i], INF);
//         for (int i = 0; i <= n; i++)
//             dp[0][i] = 0;
//         for (int t = 1; t <= k; t++) {
//             for (int i = 1; i <= n; i++) {
//                 dp[t][i] = dp[t][i - 1];
//                 if (i >= x && dp[t - 1][i - x] != INF) {
//                     dp[t][i] = Math.min(
//                         dp[t][i],
//                         dp[t - 1][i - x] + cost[i - x]
//                     );
//                 }
//             }
//         }
//         return dp[k][n];
//     }
// }
//i HATE this 
class Solution {
    TreeMap<Integer, Integer> low = new TreeMap<>();
    TreeMap<Integer, Integer> high = new TreeMap<>();

    int ls = 0, hs = 0;
    long lsum = 0, hsum = 0;

    void addLow(int x) {
        low.put(x, low.getOrDefault(x, 0) + 1);
        ls++;
        lsum += x;
    }

    void addHigh(int x) {
        high.put(x, high.getOrDefault(x, 0) + 1);
        hs++;
        hsum += x;
    }

    void removeLow(int x) {
        int c = low.get(x);
        if (c == 1) low.remove(x);
        else low.put(x, c - 1);
        ls--;
        lsum -= x;
    }

    void removeHigh(int x) {
        int c = high.get(x);
        if (c == 1) high.remove(x);
        else high.put(x, c - 1);
        hs--;
        hsum -= x;
    }

    void balance() {
        while (ls > hs + 1) {
            int v = low.lastKey();
            removeLow(v);
            addHigh(v);
        }

        while (ls < hs) {
            int v = high.firstKey();
            removeHigh(v);
            addLow(v);
        }
    }

    void add(int x) {
        if (ls == 0 || x <= low.lastKey())
            addLow(x);
        else
            addHigh(x);

        balance();
    }

    void remove(int x) {
        if (low.containsKey(x))
            removeLow(x);
        else
            removeHigh(x);

        balance();
    }

    long getCost() {
        long median = low.lastKey();

        return median * ls - lsum + hsum - median * hs;
    }

    public long minOperations(int[] nums, int x, int k) {
        int n = nums.length;
        int m = n - x + 1;

        long[] cost = new long[m];

        for (int i = 0; i < x; i++)
            add(nums[i]);

        cost[0] = getCost();

        for (int i = x; i < n; i++) {
            remove(nums[i - x]);
            add(nums[i]);
            cost[i - x + 1] = getCost();
        }

        long INF = Long.MAX_VALUE / 4;
        long[][] dp = new long[k + 1][n + 1];

        for (int i = 0; i <= k; i++)
            Arrays.fill(dp[i], INF);

        Arrays.fill(dp[0], 0);

        for (int t = 1; t <= k; t++) {
            for (int i = 1; i <= n; i++) {
                dp[t][i] = dp[t][i - 1];

                if (i >= x && dp[t - 1][i - x] != INF) {
                    dp[t][i] = Math.min(
                        dp[t][i],
                        dp[t - 1][i - x] + cost[i - x]
                    );
                }
            }
        }

        return dp[k][n];
    }
}


//gotta learn this 