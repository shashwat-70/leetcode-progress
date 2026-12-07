class Solution {
    public String makeGood(String s) {
        Stack<Character> st=new Stack<Character>();
        for(int i=0;i<s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else if(upperLower(st.peek(),s.charAt(i))){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.insert(0,st.pop());
        }
        return sb.toString();
    }
    private static boolean upperLower(char a,char b){
        if(a==b)    return false;
        if(Character.toUpperCase(a)==b) return true;
        if(Character.toLowerCase(a)==b) return true;
        return false;
    }
}