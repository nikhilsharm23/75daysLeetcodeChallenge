class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;

        int left = 0;
        int right = 0;

        int maxlength = 0;


        while(right < n - 1){
            while(right < n - 1 && arr[right] < arr[right+1]){
                right++;
            }

            if(left == right){
                left++;
                right++;
                continue;
            }


            int peak = right;


            while( right < n - 1 && arr[right] > arr[right + 1]){
                right++;
            }

            if(right > peak){
                int length = right - left  + 1;
                maxlength = Math.max(length , maxlength);
            }
            left = right;
        }

        return maxlength; 
    }

    
}