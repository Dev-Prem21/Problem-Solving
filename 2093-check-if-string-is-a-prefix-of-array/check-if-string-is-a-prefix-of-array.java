class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int m = s.length();
        int k = 0;
        for(int i=0;i<n;i++){
            int size = words[i].length();
            if(k+size>m) return false;
            for(int j=0;j<size;j++){
                char c = s.charAt(k+j);
                char ch = words[i].charAt(j);
                if(c!=ch) return false; 
            }
            k += size;
            if(k==m) return true;
        }
        return k<m ? false :true;
    }
}