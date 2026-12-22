class Solution {
    public boolean canTransform(String start, String result) {
        int n = start.length();
        if (n != result.length()) {
            return false;
        }

        int i = 0, j = 0;

        while (true) {
            while (i < n && start.charAt(i) == 'X') i++;
            while (j < n && result.charAt(j) == 'X') j++;

            // Both strings must be exhausted at the same time
            if (i == n || j == n) {
                return i == n && j == n;
            }

            if (start.charAt(i) != result.charAt(j)) {
                return false;
            }
            // 'L' can only move left: its index in result must be <= its index in start
            if (start.charAt(i) == 'L' && i < j) {
                return false;
            }
            // 'R' can only move right: its index in result must be >= its index in start
            if (start.charAt(i) == 'R' && i > j) {
                return false;
            }

            i++;
            j++;
        }
    }
}