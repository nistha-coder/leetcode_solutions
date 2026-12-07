class Solution {
    public int minimumBuckets(String h) {
        int n = h.length();
        int i=0;
        int count=0;
        StringBuilder sb = new StringBuilder(h);
        while(i<n){
            if(sb.charAt(i)=='.'){i++;continue;}
            if(i-1>=0 && sb.charAt(i-1)=='b'){
                i++;
            }else if(i+1<n && sb.charAt(i+1)=='.'){
                count++;
                sb.setCharAt(i+1,'b');
                i+=2;
            }else if(i-1>=0 && sb.charAt(i-1)=='.'){
                count++;
                i++;
            }else return -1;
        }
        return count;
    }
}