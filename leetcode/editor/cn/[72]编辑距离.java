//给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数 。
//
// 你可以对一个单词进行如下三种操作：
//
//
// 插入一个字符
// 删除一个字符
// 替换一个字符
//
//
//
//
// 示例 1：
//
//
//输入：word1 = "horse", word2 = "ros"
//输出：3
//解释：
//horse -> rorse (将 'h' 替换为 'r')
//rorse -> rose (删除 'r')
//rose -> ros (删除 'e')
//
//
// 示例 2：
//
//
//输入：word1 = "intention", word2 = "execution"
//输出：5
//解释：
//intention -> inention (删除 't')
//inention -> enention (将 'i' 替换为 'e')
//enention -> exention (将 'n' 替换为 'x')
//exention -> exection (将 'n' 替换为 'c')
//exection -> execution (插入 'u')
//
//
//
//
// 提示：
//
//
// 0 <= word1.length, word2.length <= 500
// word1 和 word2 由小写英文字母组成
//
// Related Topics 字符串 动态规划 👍 2092 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 */
class Solution {
    public int minDistance(String word1, String word2) {
        return solution0(word1, word2);
    }

    /**
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 对A插入和对B删除是等价的，对A替换和对B替换是等价的，所以可以简化为以下三种情况：
     * 1.对A插入；
     * 2.对B插入；
     * 3.对A替换；
     * <p>
     * 转移方程
     * D[i][j] 表示 A 的前 i 个字母和 B 的前 j 个字母之间的编辑距离。
     * 1、D[i][j-1] 为 A 的前 i 个字符和 B 的前 j - 1 个字符编辑距离的子问题。即对于 B 的第 j 个字符，我们在 A 的末尾添加了一个相同的字符，那么 D[i][j] 最小可以为 D[i][j-1] + 1；
     * 2、D[i-1][j] 为 A 的前 i - 1 个字符和 B 的前 j 个字符编辑距离的子问题。即对于 A 的第 i 个字符，我们在 B 的末尾添加了一个相同的字符，那么 D[i][j] 最小可以为 D[i-1][j] + 1；
     * 3、D[i][j] 和 D[i-1][j-1]  分为两种情况
     * 如果i和j位置相同 D[i][j] = D[i-1][j-1]，如果i和j位置不同 D[i][j] = D[i-1][j-1]+1，执行一次替换;
     * 状态方程需要记录没有字符串和所有字符串的情况，所以长度是0+word.length;
     */
    public int solution1(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();

        // 特殊情况，其中一个字符串长度为0
        if (m * n == 0) {
            return m + n;
        }

        int[][] dp = new int[m + 1][n + 1];

        // 初始化，其中一个字符串为0的情况，因为和i-1和j-1有关，所以两边必须先初始化
        // 0的位置需要考虑，这里是length+1遍历
        for (int i = 0; i <= m; i++) {  // 注意这里是<=，包含所有的位置m
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {     // 从1开始，到长度结束，这里从1开始也是方便从前一个位置转移
            for (int j = 1; j <= n; j++) {
                int left = dp[i - 1][j] + 1;    // A的第i字符的处理，在b的末尾添加一个相同字符
                int down = dp[i][j - 1] + 1;
                int leftDown = dp[i - 1][j - 1];
                if (word1.charAt(i - 1) != word2.charAt(j - 1)) {   // 这里比较的是前面最后的值
                    leftDown++;
                }
                dp[i][j] = Math.min(Math.min(left, down), leftDown);
            }
        }

        return dp[m][n];
    }

    public int solution0(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        if(){
            
        }

    }
}
//leetcode submit region end(Prohibit modification and deletion)
