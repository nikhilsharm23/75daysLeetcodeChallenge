class Solution {
    public int countSubstrings(String s) {
        int count = 0;


        for(int i = 0; i < s.length(); i++){
            int L = i;
            int R = i;


            while(L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)){
                count++;

                L--;
                R++;
            }


            L = i;
            R = i + 1;

            while(L >= 0 && R < s.length() && s.charAt(L) == s.charAt(R)){

                count++;
                L--;
                R++;

            }
        }


        return count;
    }
}