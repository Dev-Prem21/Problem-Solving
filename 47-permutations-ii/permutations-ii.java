class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Set<List<Integer>> ans = new HashSet<>();
        int n = nums.length;
        ArrayList<Integer> help = new ArrayList<>();
        boolean[] flag = new boolean[n];
        helper(ans,nums,help,flag);
        return new ArrayList<>(ans);
    }
    private void helper(Set<List<Integer>> ans,int[] nums,List<Integer> help,boolean[] flag){
        if(help.size() == nums.length){
            ans.add(new ArrayList<>(help));
        }
        else{
            for(int i=0;i<nums.length;i++){ 
                if(flag[i]) continue; 
                help.add(nums[i]);
                flag[i] = true;
                helper(ans,nums,help,flag);
                flag[i] = false;
                help.remove(help.size()-1);
            }
        }
    }
}