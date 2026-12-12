class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Math.abs(nums[i]);
        }
        Arrays.sort(arr);
        long x = (long)(arr[n-1])*arr[n-2]*100000;
        return x;
    }
}