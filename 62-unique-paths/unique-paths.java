class Solution {
    public int uniquePaths(int m, int n) {
        int[]prev= new int[n];
        int[] curr= new int[n];
        Arrays.fill(prev,1);
        for(int i=1;i<m;i++){
            Arrays.fill(curr,0);
            for(int j=0;j<n;j++){
                if(i==0 && j==0)continue;
                int up=0;
                int down=0;
                curr[j]=prev[j];
                if(j>0){
                    curr[j]+=curr[j-1];
                }
                
            }
            prev=curr.clone();
            
        }
        return prev[n-1];
    }
}