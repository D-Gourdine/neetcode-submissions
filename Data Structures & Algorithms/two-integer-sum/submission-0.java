class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        int[] ans = new int[2];
        for (int i = 0; i < nums.length;i++){
            int complement = target - nums[i];
            if (seen.containsKey(complement)){
                ans[0] = seen.get(complement);
                ans[1]= i;
                return ans;
            }

            else{
                seen.put(nums[i],i);
            }
        }
    return ans;

    }

}
