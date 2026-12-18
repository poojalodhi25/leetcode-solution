class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] =
                prefixNums[i] + nums[i];

            prefixCost[i + 1] =
                prefixCost[i] + cost[i];
        }

        // DP array
        long[] dp = new long[n + 1];

        dp[n] = 0;

        // Calculate minimum cost
        for (int i = n - 1; i >= 0; i--) {

            dp[i] = Long.MAX_VALUE;

            for (int j = i; j < n; j++) {

                long currentCost =
                    prefixNums[j + 1] *
                    (prefixCost[j + 1] - prefixCost[i])
                    + (long) k *
                    (prefixCost[n] - prefixCost[i])
                    + dp[j + 1];

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        return dp[0];
    }
}