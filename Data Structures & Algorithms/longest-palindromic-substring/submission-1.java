class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean[] dp = new boolean[n];
        int start = 0, maxLen = 1;

        for (int i = n - 1; i >= 0; i--) {
            // Loop j backward so dp[j - 1] still holds the value from row (i + 1)
            for (int j = n - 1; j >= i; j--) {
                if (s.charAt(i) == s.charAt(j) && (j - i <= 2 || dp[j - 1])) {
                    dp[j] = true;
                    if (j - i + 1 > maxLen) {
                        maxLen = j - i + 1;
                        start = i;
                    }
                } else {
                    dp[j] = false; // Must reset since we reuse the array
                }
            }
        }
        return s.substring(start, start + maxLen);
    }
}
