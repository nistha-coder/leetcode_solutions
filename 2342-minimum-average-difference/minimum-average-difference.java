class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx=-1;
        long left=0;
        for(int i=0;i<nums.length;i++){
            left+=nums[i];
            long temp1= left/(i+1);
            long temp2=0;
            if(i!=nums.length-1){
                temp2= (total-left)/(nums.length-1-i);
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