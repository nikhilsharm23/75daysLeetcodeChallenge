class Solution {
    public int minCostToMoveChips(int[] position) {
        int oddcount  = 0;
        int evencount = 0;
        int ans = 0;
        for(int i = 0; i < position.length; i++){
            if(position[i] % 2 == 1){
                oddcount++;
            }
            else{
                evencount++;
            }

            ans = Math.min(oddcount, evencount);
        }
        return ans;

        
    }
}