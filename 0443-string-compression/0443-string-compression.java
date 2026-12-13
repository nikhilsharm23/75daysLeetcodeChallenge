
class Solution {
    public int compress(char[] chars) {

        int n = chars.length;

        int i = 0;
        int write = 0;

        while(i < n) {

            char curr = chars[i];

            int count = 0;

            // Count same consecutive characters
            while(i < n && chars[i] == curr) {
                count++;
                i++;
            }

            // Write current character
            chars[write] = curr;
            write++;

            // Write count
            if(count > 1) {

                String num = String.valueOf(count);

                for(int j = 0; j < num.length(); j++) {
                    chars[write] = num.charAt(j);
                    write++;
                }
            }
        }

        return write;
    }
}
