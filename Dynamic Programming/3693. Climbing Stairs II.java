class Solution {
    private int getCost(int i, int j, int[] costs) {
        return (costs[j - 1] + ((j - i) * (j - i)));

    }

    private int getMinClimb(int i, int[] costs, int[] dp) {
        int n = costs.length;
        if (i == n) {
            return 0;
        }

        if(dp[i] != -1) return dp[i];

        int cost = Integer.MAX_VALUE;

        int j = i + 1;
        if (j <= n) {
            cost = getMinClimb(j, costs, dp) + getCost(i, j, costs);
        }

        j = i + 2;
        if (j <= n) {
            cost = Math.min(cost, getMinClimb(j, costs, dp) + getCost(i, j, costs));

        }

        j = i + 3;
        if (j <= n) {
            cost = Math.min(cost, getMinClimb(j, costs, dp) + getCost(i, j, costs));
        }

        return dp[i] = cost;
    }

    public int climbStairs(int n, int[] costs) {
        int ans = 0;
        int[] dp = new int[n];
        for(int i=0; i<n; i++){
            dp[i] = -1;
        }

        ans = getMinClimb(0, costs, dp);

        return ans;
    }
}