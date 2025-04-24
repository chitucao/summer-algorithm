//给定两个字符串 text1 和 text2，返回这两个字符串的最长 公共子序列 的长度。如果不存在 公共子序列 ，返回 0 。
//
// 一个字符串的 子序列 是指这样一个新的字符串：它是由原字符串在不改变字符的相对顺序的情况下删除某些字符（也可以不删除任何字符）后组成的新字符串。
//
//
// 例如，"ace" 是 "abcde" 的子序列，但 "aec" 不是 "abcde" 的子序列。
//
//
// 两个字符串的 公共子序列 是这两个字符串所共同拥有的子序列。
//
//
//
// 示例 1：
//
//
//输入：text1 = "abcde", text2 = "ace"
//输出：3
//解释：最长公共子序列是 "ace" ，它的长度为 3 。
//
//
// 示例 2：
//
//
//输入：text1 = "abc", text2 = "abc"
//输出：3
//解释：最长公共子序列是 "abc" ，它的长度为 3 。
//
//
// 示例 3：
//
//
//输入：text1 = "abc", text2 = "def"
//输出：0
//解释：两个字符串没有公共子序列，返回 0 。
//
//
//
//
// 提示：
//
//
// 1 <= text1.length, text2.length <= 1000
// text1 和 text2 仅由小写英文字符组成。
//
// Related Topics 字符串 动态规划 👍 894 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * #Plus
 * 牛客 最长公共子串  https://www.nowcoder.com/practice/f33f5adc55f444baa0e0ca87ad8a6aac
 */
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        return solution0(text1, text2);
    }

    /**
     * BM65 最长公共子序列 （求长度）
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 递推公式：两个指针i、j，比较当前两个字符串是否相等，即i-1和j-1的字符串相等
     * （减去1是因为默认从1开始，减去就是从字符串的0位置开始）；
     * 1.若相等 dp[i][j] = dp[i-1][j-1] + 1；
     * 2.若不相等 dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1])；
     */
    public int solution1(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m + 1][n + 1]; // 其中一个为空，那么序列坑定为0，所以dp[0][0]默认就是0，需要预留出来
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char ch1 = text1.charAt(i - 1);
                char ch2 = text2.charAt(j - 1);
                if (ch1 == ch2) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;   // 表示当前字符串相等，所以+1
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);   // 否则取前一个位置的结果
                }
            }
        }
        return dp[m][n];
    }

    /**
     * BM65 最长公共子序列 （倒推字符串）
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 状态：dp[i][j] 表示 text 1[0:i] 和 text 2[0:j] 的最长公共子序列的长度
     * 递推公式：两个指针i、j，比较当前两个字符串是否相等，即i-1和j-1的字符串相等
     * （减去1是因为默认从1开始，减去就是从字符串的0位置开始）；
     * 1.若相等 dp[i][j] = dp[i-1][j-1] + 1；
     * 2.若不相等 dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1])；
     */
    public int solution2(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m + 1][n + 1]; // 其中一个为空，那么序列坑定为0，所以dp[0][0]默认就是0，需要预留出来
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                char ch1 = text1.charAt(i - 1);
                char ch2 = text2.charAt(j - 1);
                if (ch1 == ch2) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;   // 表示当前字符串相等，所以+1
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);   // 否则取前一个位置的结果
                }
            }
        }
        int ans = dp[m][n];

        // 倒推出整个字符串的长度
        StringBuilder sb = new StringBuilder();
        while (m > 0 && n > 0) {   // 注意是and操作，只要有一个为0肯定没有公共字符串，同时注意这里是>0
            if (text1.charAt(m - 1) == text2.charAt(n - 1)) {
                sb.append(text1.charAt(m - 1));
                n--;
                m--;
            } else {
                if (dp[m - 1][n] > dp[m][n - 1]) {
                    m--;
                } else {
                    n--;
                }
            }
        }
        System.out.println(sb.reverse().toString());
//        int divide = 1 / 0;   // 用于打印结果
        return ans;
    }


    /**
     * BM66 最长公共子串  https://www.nowcoder.com/practice/f33f5adc55f444baa0e0ca87ad8a6aac
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(1)
     * #思路
     * 递推公式：考虑两个字符串最后一个元素
     * 1.如果相等，dp[i][j] = dp[i-1][j-1]+1；
     * 1.如果不相等，dp[i][j] = 0；
     * 主要是每次循环中判断最大长度和记录最后元素的索引；
     * 如果要返回最长字符串，定义变量maxLen记录最大长度，定义变量maxLastIndex记录最后的那个位置，然后字符串截取一下；
     * 注意这里是公共字符串是连续的，子序列可以不连续；
     */
    public String LCS(String str1, String str2) {
        int maxLen = 0;         // 字符串的长度
        int lastMaxIndex = 0;   // 字符串截取的末尾
        int m = str1.length();
        int n = str2.length();

        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if (dp[i][j] > maxLen) {    // 注意这里的判断
                        maxLen = dp[i][j];
                        lastMaxIndex = i - 1; // 注意这里字符串上面的索引需要减去1
                    }
                } else {
                    dp[i][j] = 0;   // 不是序列，直接置零
                }
            }
        }
        return str1.substring(lastMaxIndex + 1 - maxLen, lastMaxIndex + 1);
    }

    public int solution0(String text1, String text2) {
        if (text1 == null || text2 == null) {
            return 0;
        }

        int m = text1.length();
        int n = text2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        int ans = dp[m][n];

        StringBuilder sb = new StringBuilder();
        while (m > 0 && n > 0) {
            if (text1.charAt(m - 1) == text2.charAt(n - 1)) {
                sb.append(text1.charAt(m - 1));
                m--;
                n--;
            } else {
                if (dp[m - 1][n] > dp[m][n - 1]) {
                    m--;
                } else {
                    n--;
                }
            }
        }
        System.out.println(sb.reverse().toString());

//        int a = 1 / 0;

        return ans;

    }
}
//leetcode submit region end(Prohibit modification and deletion)
