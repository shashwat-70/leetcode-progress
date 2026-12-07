class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty() || st.peek()!=s.charAt(i)){
                st.push(s.charAt(i));
            }
            else{
                st.pop();
            }
        }
        while(!st.isEmpty()){
            sb.insert(0,st.pop());
        }
        return sb.toString();
    }
}