class Solution {
    int ans=0;
    public void merge(int[] arr, int s,int mid, int e){
        int[] temp = new int[e-s+1];
        int i=s;
        int j=mid+1;
        int k=0;
        while(i<=mid && j<=e){
               while(i<=mid && arr[i]<=2L*arr[j]){
                  i++;
               }
               ans+=mid-i+1;
               j++;
        }
        i=s;
        j=mid+1;
        while(i<=mid && j<=e){
            if(arr[i]<=arr[j]){ 
                temp[k]=arr[i];
                i++;
            }else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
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
    public void mergesort(int[] arr, int s, int e){
        if(s==e)return;
        int mid=(s+e)/2;
        mergesort(arr,s,mid);
        mergesort(arr,mid+1,e);
        merge(arr,s,mid,e);
    }
    public int reversePairs(int[] nums) {
        mergesort(nums,0,nums.length-1);
        return ans;
    }
}