class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] pre= new long[nums.length];
        pre[0]=nums[0];
        for(int i=1;i<nums.length;i++){
            pre[i]=pre[i-1]+nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx=-1;
        for(int i=0;i<nums.length;i++){
            long temp1= pre[i]/(i+1);
            long temp2=0;
            if(i!=nums.length-1){
               temp2=(pre[nums.length-1]-pre[i])/(nums.length-i-1);
            }
            long diff=  Math.abs(temp1-temp2);
            if(min>diff){
                min=diff;
                idx=i;
            }
        }
        return idx;
    }
}