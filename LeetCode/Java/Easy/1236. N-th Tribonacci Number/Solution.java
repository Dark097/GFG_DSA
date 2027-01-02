class Solution {
    public int tribonacci(int n) {
       int[] dp = new int[n+1];
       return trib(n,dp);
    }
    static int trib(int n , int[] dp){
        if(n<=1) return n;
        if (n==2) return 1;
        if(dp[n]!=0) return dp[n];
        return dp[n] = trib(n-1,dp)+ trib(n-2,dp) + trib(n-3,dp);
    }
    
}