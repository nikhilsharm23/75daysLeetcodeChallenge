class Solution {
    public int threeSumMulti(int[] arr, int target) {
        int MOD = 1000000007;

        int[]freq = new int[101];

        for(int num: arr){
            freq[num]++;
        }

        long ans = 0;


        for(int i = 0; i <= 100; i++){
            for(int j = i; j <= 100; j++){
                for(int k = j; k <= 100; k++){

                    if(i + j + k == target){
                        if(i == j && j == k){
                            ans += (long)freq[i] * (freq[i]-1) * (freq[i]-2) / 6;
                        }

                        else if( i == j){
                            ans += (long)freq[i] * (freq[i]-1) / 2 * freq[k];
                        }

                        else if(j == k){

                            ans += (long)freq[i] * freq[j] * (freq[j]-1)/2;
                        }

                        else{
                            ans += (long)freq[i] * freq[j] * freq[k];
                        }


                        ans %= MOD;
                    }
                }
            }
        }

        return (int) ans;
    }
}