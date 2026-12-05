class Solution {
    public String resultingString(String s) {
        Stack<Character> st= new Stack<>();
        st.push(s.charAt(0));
         for(int i=1;i<s.length();i++){
            if(st.isEmpty())st.push(s.charAt(i));
            else{
                int x= s.charAt(i)-'a';
                int y= st.peek()-'a';
                if(Math.abs(x-y)==1||Math.abs(x-y)==25){
                    st.pop();
                }else st.push(s.charAt(i));
            }
         }
         StringBuilder sb = new StringBuilder();
         while(!st.isEmpty()){
            sb.append(st.peek());
            st.pop();
         }
         return sb.reverse().toString();
    }
 }