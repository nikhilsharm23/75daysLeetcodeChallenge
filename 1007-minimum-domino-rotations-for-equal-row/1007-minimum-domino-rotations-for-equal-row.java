class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int ans1 = check(tops[0] , tops , bottoms);
        int ans2 = check(bottoms[0] , tops ,bottoms);


        if(ans1 == -1 && ans2 == -1){
            return -1;
        }

        if(ans1 == -1){
            return ans2;
        }

        if(ans2 == -1){
            return ans1;
        }


        return Math.min(ans1 , ans2);
    }

    public int check(int target, int []tops , int [] bottoms){
        int topro = 0;
        int bottomro = 0;

        for(int i = 0 ; i < tops.length; i++){
            if(tops[i] != target && bottoms[i] != target ){
                return -1;
            }

            if(tops[i] != target){
                topro++;
            }

            if(bottoms[i] != target){
                bottomro++;
            }
        }
        return Math.min(topro , bottomro );
    }
}