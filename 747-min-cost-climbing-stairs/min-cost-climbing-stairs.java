class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n =cost.length;
        int prev2=0;
        int prev1=cost[n-1];
        for(int i=n-2;i>=0;i--){
           int x= cost[i]+Math.min(prev1,prev2);
           prev2=prev1;
           prev1=x;
        }
        return Math.min(prev2,prev1);
    }
}