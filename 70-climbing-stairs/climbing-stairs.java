class Solution {
    public int helper(int[] dp, int n, int i){
        if(i==n)return 1;
        if(i>n)return 0;
        if(dp[i]!=-1)return dp[i];
        return dp[i]=helper(dp,n,i+1)+helper(dp,n,i+2);
    }
    public int climbStairs(int n) {
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        return helper(dp,n,0);
    }
}