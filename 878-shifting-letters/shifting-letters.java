class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int sum = 0;
        StringBuilder sb = new StringBuilder();
        int n = shifts.length;
        for(int i=n-1;i>=0;i--){
            sum=(sum+shifts[i])%26;
            int pos = s.charAt(i) - 'a';
            pos = (int)((pos + sum) % 26);
            sb.append((char)('a' + pos));
        }
        return sb.reverse().toString();
    }
}