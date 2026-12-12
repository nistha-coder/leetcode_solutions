class Solution {
    public int rob(int[] nums) {
        int n =nums.length;
        if(n==1)return nums[0];
        // if(n==2)return Math.max(nums[0],nums[1]);
        int prev1=0;
        int prev2= nums[n-2];
        for(int i=n-3;i>=0;i--){
            int x= Math.max(nums[i]+prev1,prev2);
            prev1=prev2;
            prev2=x;
        }
        int temp1=0;
        int temp2=nums[n-1];
        for(int i=n-2;i>=1;i--){
            int x= Math.max(nums[i]+temp1,temp2);
            temp1=temp2;
            temp2=x;
        }
        return Math.max(temp2,prev2);
    }
}