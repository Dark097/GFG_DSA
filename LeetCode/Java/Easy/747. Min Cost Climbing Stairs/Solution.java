class Solution {
    static int reach(int i, int[] cost, int[] dp) {
    if (i <= 1) return cost[i];
    if (dp[i] !=-1) return dp[i];
    int one = reach(i- 1, cost, dp);
    int two = reach(i- 2, cost, dp);
    return dp[i] = cost[i] + Math.min(one, two);
}
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        return Math.min(reach(n- 1, cost, dp), reach(n- 2, cost, dp));
    }
}