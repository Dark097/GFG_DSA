//    recursion +memoization  == top-down dp == recursive dp
// class Solution {
//     public int fibo(int n,int[] dp){
//         if(n<=1){
//             return n;
//         }
//         if (dp[n]!=0) return dp[n];
//         return dp[n] = fibo(n-1,dp)+fibo(n-2,dp);

//     }
//     public int fib(int n) {
//        int[] dp = new int [n+1];
//         return fibo(n,dp);

//     }
// }


// tabulation method  == bottom - up dp = iterative dp
class Solution{

    public int fib(int n ){
        if (n<=1){
            return n;
        }
        int[] dp = new int[n+1];
        int i=0;
        dp[0]=0;
        dp[1]=1;
        for (i=2;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}