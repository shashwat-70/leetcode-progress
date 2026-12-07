class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st=new Stack<Integer>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                int a=st.pop();
                int b=st.pop();
                int c=a+b;
                st.push(b);
                st.push(a);
                st.push(c);
            }
            else if(operations[i].equals("D")){
                st.push(2*st.peek());
            }
            else if(operations[i].equals("C")){
                st.pop();
            }
            else{
                st.push(toNumber(operations[i])); //Integer.parseInt(operations[i])
            }
        }
        int sum=0;
        while(!st.isEmpty()){
            sum+=st.pop();
        }
        return sum;
    }
    private static int toNumber(String s){// Inbuilt-> Integer.parseInt()
        int num=0;
        int temp=0;
        if(s.charAt(0)=='-'){
            temp=1;
        }
        for(int i=temp;i<s.length();i++){
            num*=10;
            num+=s.charAt(i)-'0';
        }
        if(temp==1) num*=-1;
        return num;
    }
}