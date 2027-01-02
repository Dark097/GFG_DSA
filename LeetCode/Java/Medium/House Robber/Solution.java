class Solution {
    public int rob(int[] nums) {
        int n= nums.length;
        int [] dp = new int[n];
        Arrays.fill(dp,-1);
        return Math.max(reach(n-1,dp,nums),reach(n-2,dp,nums));

    }
    public int reach(int i , int[] dp ,int[] nums){
        if(i<=1) return nums[i];
        if(dp[i]!= -1) return dp[i];
        
        int two = reach(i- 2, dp,  nums);
        return dp[i] = nums[i] + two;

    }
}