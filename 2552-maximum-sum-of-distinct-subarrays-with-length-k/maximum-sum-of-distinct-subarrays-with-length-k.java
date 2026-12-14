class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        long  max = 0;
        long sum = 0;
        int l = 0;
        int r = 0;
        HashMap<Integer, Integer> map= new HashMap<>();
        while(r < nums.length){
            sum += nums[r];
            map.put(nums[r], map.getOrDefault(nums[r], 0)+1);
            if(r-l+1<k) r++;

            else if(r-l+1 == k){
                if(map.size() == k){
                    max = Math.max(max, sum);
                }
                sum -= nums[l];
                map.put(nums[l], map.get(nums[l])-1);
                if(map.get(nums[l]) == 0){
                    map.remove(nums[l]);
                }
                l++;
                r++;
            }
            
        }
        return max;
        
    }
}