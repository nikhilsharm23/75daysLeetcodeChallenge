class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);

        return count(nums , upper)-count(nums,lower-1);
    }
    public long count(int[] nums , int target){
        int left = 0;
        int right = nums.length-1;

        long count = 0;
        while(left < right){

            int sum = nums[left] + nums[right];

            if(sum <= target){
                count += right - left;
                left++;
            }
            else{
                right--;
            }
        }

        return count;
    }
}