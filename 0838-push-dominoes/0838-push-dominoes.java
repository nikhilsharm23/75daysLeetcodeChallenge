class Solution {
    public String pushDominoes(String dominoes) {
        String s = "L"+dominoes+"R";
        char [] arr = s.toCharArray();

        int i = 0;
        int j = 1;


        while(j<arr.length){

            if(arr[j] == '.'){
                j++;
                continue;
            }
            if(arr[i] == 'L' && arr[j] == 'L'){
                for(int k = i + 1; k < j; k++){
                    arr[k] = 'L';
                }
            }
            else if(arr[i] == 'R' && arr[j] == 'R'){
                for(int k = i+1; k <j; k++){
                    arr[k] = 'R';
                }
            }
            else if(arr[i] == 'R' && arr[j] == 'L'){
                int left = i+1;
                int right = j-1;


                while(left < right){
                    arr[left] = 'R';
                    arr[right] = 'L';

                    left++;
                    right--;
                }
            }
            else if(arr[i] == 'L' && arr[j] == 'R'){

            }

            i = j;
            j++;
        }

        return new String(arr , 1 , arr.length-2);
    }
}