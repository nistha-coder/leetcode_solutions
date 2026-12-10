class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<op.length;i++){
            int x= map.get(op[i][0]);
            nums[x]=op[i][1];
            map.put(op[i][1],x);
        }
        return nums;
    }
}