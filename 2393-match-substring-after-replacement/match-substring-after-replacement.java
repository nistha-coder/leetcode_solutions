class Solution {
    public boolean matchReplacement(String s, String sub, char[][] maps) {
        boolean ans=false;
        int n =s.length();
        int m=sub.length();
        int k =maps.length;
        HashMap<Character,HashSet<Character>> map = new HashMap<>();
        for(int i=0;i<k;i++){
            if(!map.containsKey(maps[i][0])){
               map.put(maps[i][0],new HashSet<>());
            }
             map.get(maps[i][0]).add(maps[i][1]);
        }
        for(int i=0;i<n-m+1;i++){
            boolean pos=true;
            for(int j=0;j<m;j++){
                if(sub.charAt(j)!=s.charAt(i+j)){ 
                    if(!map.containsKey(sub.charAt(j))|| !map.get(sub.charAt(j)).contains(s.charAt(i+j))){
                        pos=false;
                        break;
                    }
                }
            }
            if(pos)return true;
        }
        return false;
    }
}