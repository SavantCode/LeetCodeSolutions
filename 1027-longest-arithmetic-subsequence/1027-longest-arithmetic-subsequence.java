class Solution {
    public int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int maxLen = 2;
        // dp[i][diff + 500] = longest arithmetic subsequence ending at index i with difference `diff`
        int[][] dp = new int[n][1001];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int diff = nums[i] - nums[j] + 500;
                
                // If dp[j][diff] is 0, nums[j] starts a new pair of length 2; otherwise extend it by 1
                dp[i][diff] = (dp[j][diff] == 0 ? 1 : dp[j][diff]) + 1;
                
                maxLen = Math.max(maxLen, dp[i][diff]);
            }
        }

        return maxLen;
    }
}
