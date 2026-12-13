class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2!=0){
                char ch=(char)(s.charAt(i-1)+s.charAt(i)-'0');
                str.append(ch);
            }
            else{
                str.append(s.charAt(i));
            }
        }
        return str.toString();
    }
}