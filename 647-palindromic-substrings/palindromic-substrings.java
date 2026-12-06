class Solution {
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<=n;j++){
                if(isSub(s.substring(i,j))) count++;
            }
        }
        return count;
    }
    private boolean isSub(String s){
        int n = s.length();
        if(n<=1) return true;
        int i=0,j=n-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
}