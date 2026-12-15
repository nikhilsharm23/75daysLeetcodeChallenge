
class Solution {
    public String findLongestWord(String s, List<String> dictionary) {

        String ans = "";

        for(int k = 0; k < dictionary.size(); k++) {

            String word = dictionary.get(k);

            int i = 0;
            int j = 0;

            while(i < s.length() && j < word.length()) {

                if(s.charAt(i) == word.charAt(j)) {
                    j++;
                }

                i++;
            }

            if(j == word.length()) {

                if(word.length() > ans.length() ||
                   (word.length() == ans.length() &&
                    word.compareTo(ans) < 0)) {

                    ans = word;
                }
            }
        }

        return ans;
    }
}
