class Solution {
    public String removeKdigits(String num, int k) {
        if(k==num.length())   return "0";
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<num.length()){
            while(k>0 && sb.length()>0 && sb.charAt(sb.length()-1)>num.charAt(i)){
                sb.deleteCharAt(sb.length()-1);
                k--;
            }
            sb.append(num.charAt(i));
            i++;
        }
        while(k>0){
            sb.deleteCharAt(sb.length()-1);
            k--;
        }
        while(sb.length()>0 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        return sb.length()==0 ? "0":sb.toString();
    }
}