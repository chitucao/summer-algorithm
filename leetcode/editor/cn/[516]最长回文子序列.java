//给你一个字符串 s ，找出其中最长的回文子序列，并返回该序列的长度。 
//
// 子序列定义为：不改变剩余字符顺序的情况下，删除某些字符或者不删除任何字符形成的一个序列。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "bbbab"
//输出：4
//解释：一个可能的最长回文子序列为 "bbbb" 。
// 
//
// 示例 2： 
//
// 
//输入：s = "cbbd"
//输出：2
//解释：一个可能的最长回文子序列为 "bb" 。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 1000 
// s 仅由小写英文字母组成 
// 
//
// Related Topics 字符串 动态规划 👍 1450 👎 0

/**
 * 解法1：动态规划
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int longestPalindromeSubseq(String s) {
        return solution1(s);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n^2)
     */
    public int solution1(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];

        // i要倒序遍历，因为是向外扩展，i依赖i+1
        for (int i = n - 1; i >= 0; i--) {
            // 单个字符串肯定是回文
            dp[i][i] = 1;

            // j要正序遍历，因为是向外扩展，j依赖j-1
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                } else {
                    // 例如cbbd  0-3 依赖于bbd或者cbb
                    dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                }
            }
        }
        return dp[0][n - 1];
    }
}
//leetcode submit region end(Prohibit modification and deletion)
