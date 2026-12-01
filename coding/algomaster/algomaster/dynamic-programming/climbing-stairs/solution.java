class Solution {
    int solve(int n,int[] dp){
        if(n<0){
            return 0;
        }
        if(dp[n]!=-1){
            return dp[n];
        }
        if(n==0){
            return 1;
        }
        dp[n] = solve(n-1,dp) + solve(n-2,dp);
        return dp[n];
    }
    public int climbStairs(int n) {
        int dp[] = new int[n+1];
        for(int i=0;i<n+1;i++){
            dp[i] = -1;
        }
        return solve(n,dp);
    }
}