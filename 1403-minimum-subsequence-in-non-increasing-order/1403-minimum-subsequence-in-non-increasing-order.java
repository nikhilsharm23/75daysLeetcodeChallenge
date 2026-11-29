class Solution {
    public List<Integer> minSubsequence(int[] nums) {
        
        Arrays.sort(nums);

        int total = 0;
        for(int num : nums){
            total += num;
        }

        int sum = 0;

        List<Integer> ans = new ArrayList<>();

        for(int i = nums.length - 1; i >= 0; i--){
            sum += nums[i];
            ans.add(nums[i]);
            if(sum > total - sum){
                break;
            }
        }

        return ans;
    }
}