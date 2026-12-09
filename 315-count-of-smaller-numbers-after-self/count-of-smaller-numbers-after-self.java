class Solution {
    int[] ans;
    public void merge(int[][] arr, int s,int mid, int e){
        int[][] temp = new int[e-s+1][2];
        int i=s;
        int j=mid+1;
        int k=0;
        int count=0;
        
        while(i<=mid && j<=e){
           if(arr[i][0]>arr[j][0]){
             count++;
             temp[k]=arr[j];
             j++;
           }else{
            temp[k]=arr[i];
            ans[arr[i][1]]+=count;
            i++;
           }
           k++; 
        }
        while(i<=mid){
            ans[arr[i][1]]+=count;
            temp[k]=arr[i];
            i++;
            k++;
        }
        while(j<=e){
            temp[k]=arr[j];
            j++;
            k++;
        }
        i=s;
        k=0;
        while(i<=e){
            arr[i]=temp[k];
            i++;
            k++;
        }
    }
    public void mergesort(int[][] arr, int s, int e){
        if(s==e)return;
        int mid=(s+e)/2;
        mergesort(arr,s,mid);
        mergesort(arr,mid+1,e);
        merge(arr,s,mid,e);
    }
    public List<Integer> countSmaller(int[] num) {
        ans= new int[num.length];
        
        int[][] nums=new int[num.length][2];
        for(int i=0;i<nums.length;i++){
            nums[i][0]=num[i];
            nums[i][1]=i;
        }
        mergesort(nums,0,nums.length-1);
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            list.add(ans[i]);
        }
        return list;
    }
}