//给你一个字符串 sequence ，如果字符串 word 连续重复 k 次形成的字符串是 sequence 的一个子字符串，那么单词 word 的 重复值为
// k 。单词 word 的 最大重复值 是单词 word 在 sequence 中最大的重复值。如果 word 不是 sequence 的子串，那么重复值 k
//为 0 。
//
// 给你一个字符串 sequence 和 word ，请你返回 最大重复值 k 。
//
//
//
// 示例 1：
//
//
//输入：sequence = "ababc", word = "ab"
//输出：2
//解释："abab" 是 "ababc" 的子字符串。
//
//
// 示例 2：
//
//
//输入：sequence = "ababc", word = "ba"
//输出：1
//解释："ba" 是 "ababc" 的子字符串，但 "baba" 不是 "ababc" 的子字符串。
//
//
// 示例 3：
//
//
//输入：sequence = "ababc", word = "ac"
//输出：0
//解释："ac" 不是 "ababc" 的子字符串。
//
//
//
//
// 提示：
//
//
// 1 <= sequence.length <= 100
// 1 <= word.length <= 100
// sequence 和 word 都只包含小写英文字母。
//
//
// Related Topics 字符串 动态规划 字符串匹配 👍 163 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：动态规划
 */
class Solution {
    public int maxRepeating(String sequence, String word) {
        return solution1(sequence, word);
    }

    /**
     * 动态规划
     * 时间复杂度    O(mn)   m是sequence的长度，n是word的长度
     * 空间复杂度    O(m)
     * <p>
     * #思路
     * 记录sequence的每一个位置为结束位置，判断该位置前是否恰好匹配一个word，只有匹配了，valid=1
     * -1.f[i]=f[i-|word|]+1    valid[i]=1 && i>=|word|
     * -2.1                     valid[i]=1 && i=|word|-1
     * -3.0                     其他情况
     */
    public int solution1(String sequence, String word) {
        int n = sequence.length();
        int m = word.length();

        // 提前判断
        if (n < m) {
            return 0;
        }

        int[] dp = new int[n];

        for (int i = m - 1; i < n; i++) {
            boolean valid = true;
            for (int j = 0; j < m; j++) {
                if (sequence.charAt(i + j - m + 1) != word.charAt(j)) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                // 这里应该用1，官方题解有问题
                dp[i] = i == m - 1 ? 1 : dp[i - m] + 1;
            }
        }
        return Arrays.stream(dp).max().getAsInt();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
