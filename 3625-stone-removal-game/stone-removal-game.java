class Solution {
    public boolean canAliceWin(int n) {
        int i=10;
        while(true){
            if(n<i){
                if(i%2==0)return false;
                return true;
            }
            n-=i;
            i--;
        }
    
       
    }

}