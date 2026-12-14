class Solution {
    public int solve(int[] nums, int goal){
        int n = nums.length;
        int l =0;
        int r =0;
        int count = 0;
        int sum = 0;
        while(r < n){
            sum += nums[r];
            while(l <= r && sum > goal){
                sum -= nums[l];
                l++;
            }
            count += (r-l+1);
            r++;
           
        }
        return count;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return solve(nums, goal) - solve(nums, goal-1);
    }
}