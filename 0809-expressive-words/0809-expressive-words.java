
class Solution {
    public int expressiveWords(String s, String[] words) {

        int count = 0;

        for(int k = 0; k < words.length; k++) {

            String word = words[k];

            int i = 0;
            int j = 0;

            boolean valid = true;

            while(i < s.length() && j < word.length()) {

                if(s.charAt(i) != word.charAt(j)) {
                    valid = false;
                    break;
                }

                char curr = s.charAt(i);

                int countS = 0;
                int countW = 0;

                while(i < s.length() && s.charAt(i) == curr) {
                    countS++;
                    i++;
                }

                while(j < word.length() && word.charAt(j) == curr) {
                    countW++;
                    j++;
                }

                if(countS < 3 && countS != countW) {
                    valid = false;
                    break;
                }

                if(countS >= 3 && countW > countS) {
                    valid = false;
                    break;
                }
            }

            if(valid && i == s.length() && j == word.length()) {
                count++;
            }
        }

        return count;
    }
}
