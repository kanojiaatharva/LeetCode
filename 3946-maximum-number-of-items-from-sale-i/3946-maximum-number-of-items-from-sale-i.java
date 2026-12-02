import java.util.*;

class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] bonus = new int[n];
        
        for (int i = 0; i < n; i++) {

            int factorI = items[i][0];

            for (int j = 0; j < n; j++) {

                if (i == j) continue;

                int factorJ = items[j][0];

                if (factorJ % factorI == 0) {
                    bonus[i]++;
                }
            }
        }

        long[] dp = new long[budget + 1];

        Arrays.fill(dp, Long.MIN_VALUE);

        dp[0] = 0;

        for (int i = 0; i < n; i++) {

            int cost = items[i][1];

            long[] ndp = dp.clone();
            
            for (int b = budget; b >= cost; b--) {

                if (dp[b - cost] == Long.MIN_VALUE) continue;

                ndp[b] = Math.max(
                        ndp[b],
                        dp[b - cost] + 1 + bonus[i]
                );
            }
            
            for (int b = cost; b <= budget; b++) {

                if (ndp[b - cost] == Long.MIN_VALUE) continue;

                ndp[b] = Math.max(
                        ndp[b],
                        ndp[b - cost] + 1
                );
            }

            dp = ndp;
        }

        long ans = 0;

        for (long val : dp) {
            ans = Math.max(ans, val);
        }

        return (int) ans;
    }
}