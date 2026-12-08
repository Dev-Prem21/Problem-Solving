class Solution {
    public int minimumAverageDifference(int[] nums) {
        Long ans = Long.MAX_VALUE;
        int end = -1;
        int n = nums.length;
        long[] pref = new long[n];
        long[] suff = new long[n];
        long sum1=0;
        long sum2=0;
        for(int i=0;i<n;i++){
            sum1+=nums[i];
            pref[i]=sum1;
        }
        for(int i=0;i<n-1;i++){
            sum2+=nums[n-i-1];
            suff[n-i-2]=sum2;
        }
        long x;
        for(int i=0;i<n;i++){ 
            if(i!=n-1) x = Math.abs(pref[i]/(i+1)-suff[i]/(n-i-1));
            else x = Math.abs(pref[i]/n);
            if(ans>x){
                ans = x;
                end = i;
            }
        }
        return end;
    }
}