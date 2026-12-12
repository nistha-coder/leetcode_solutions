class Solution {
    public int helper(int[]dp,int[]cost,int i,int n){
        if(i>=n)return 0;
        if(dp[i]!=-1)return dp[i];
        return dp[i]=cost[i]+Math.min(helper(dp,cost,i+1,n),helper(dp,cost,i+2,n));
    }
    public int minCostClimbingStairs(int[] cost) {
        int n =cost.length;
        int[] dp = new int[n];
        Arrays.fill(dp,-1);
        helper(dp,cost,0,n);
        return Math.min(dp[0],dp[1]);
    }
}