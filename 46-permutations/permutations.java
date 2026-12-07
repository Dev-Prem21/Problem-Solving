class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;
        ArrayList<Integer> help = new ArrayList<>();
        helper(ans,nums,help);
        return ans;
    }
    private void helper(List<List<Integer>> ans,int[] nums,List<Integer> help){
        if(help.size() == nums.length){
            ans.add(new ArrayList<>(help));
        }
         else{
            for(int i=0;i<nums.length;i++){ 
                if(help.contains(nums[i])) continue; 
                help.add(nums[i]);
                helper(ans,nums,help);
                help.remove(help.size()-1);
            }
        }
    }
}