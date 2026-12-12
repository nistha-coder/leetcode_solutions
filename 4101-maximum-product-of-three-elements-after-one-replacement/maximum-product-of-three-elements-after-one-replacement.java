class Solution {
    public long maxProduct(int[] nums) {
        long max1=Integer.MIN_VALUE;
        long max2=max1;
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
            if(max1==Integer.MIN_VALUE){
                max1=nums[i];
            }else if(max1<=nums[i]){
                max2=max1;
                max1=nums[i];
            }else if(max2<nums[i])max2=nums[i];
        }
        return (long)(max1*max2*100000);
    }
}