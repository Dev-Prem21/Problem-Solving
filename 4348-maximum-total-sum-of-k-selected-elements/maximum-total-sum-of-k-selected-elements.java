class Solution {
    public long maxSum(int[] nums, int k, int mul) {
        long sum = 0;
        int n = nums.length-1;
        Arrays.sort(nums);
        int i=0;
        while(i<k){
            if(mul!=0){
                sum+=((long)nums[n-i]*mul);
                mul--;
            }
            else sum+=(long)nums[n-i];
            i++;
        }
        return sum;
    }
}