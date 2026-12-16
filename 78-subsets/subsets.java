class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> ds = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        fun(nums, 0, ds, ans);
        return ans;
    }
    public static void fun(int[] nums, int idx, List<Integer> ds, List<List<Integer>> ans){
    if(idx >= nums.length){
    ans.add(new ArrayList<>(ds));
    return;
    }
    ds.add(nums[idx]);
    fun(nums, idx+1, ds,ans);
    ds.remove(ds.size()-1);
    fun(nums,idx+1, ds, ans);
    }
}