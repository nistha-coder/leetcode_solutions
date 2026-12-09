class Solution {
    public boolean matchReplacement(String s, String sub, char[][] map) {
        boolean ans=false;
        int n =s.length();
        int m=sub.length();
        int k =map.length;
        boolean[][] check= new boolean[123][123];
        for(int i=0;i<k;i++){
            check[map[i][0]][map[i][1]]=true;
        }
        for(int i=0;i<n-m+1;i++){
            boolean pos=true;
            for(int j=0;j<m;j++){
                if(sub.charAt(j)!=s.charAt(i+j)&& !check[sub.charAt(j)][s.charAt(i+j)]){ 
                    pos=false;
                    break;
                }
            }
            if(pos)return true;
        }
        return false;
    }
}