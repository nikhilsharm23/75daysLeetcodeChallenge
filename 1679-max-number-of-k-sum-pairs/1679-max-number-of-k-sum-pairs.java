class Solution {
    public int maxOperations(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();

        int count = 0;

        for(int i = 0; i < nums.length; i++){
            int req = k - nums[i];

            if(map.containsKey(req)){
                count++;

                map.put(req , map.get(req) - 1);

                if(map.get(req) == 0){
                    map.remove(req);
                }
            }
            else{
                map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1);
            }
        }

        return count;
    }
}