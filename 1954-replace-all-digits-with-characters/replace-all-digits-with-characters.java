class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i=0;i<n;i++){
            char ch = s.charAt(i);
            if(i%2==0){
                sb.append(ch);
            }  
            else{
                int c = s.charAt(i)-'0';
                sb.append((char)(s.charAt(i-1)+c));
            }
        }
        return sb.toString();
    }
}