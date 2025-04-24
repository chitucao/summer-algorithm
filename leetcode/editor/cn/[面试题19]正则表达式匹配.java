//请实现一个函数用来匹配包含'. '和'*'的正则表达式。模式中的字符'.'表示任意一个字符，而'*'表示它前面的字符可以出现任意次（含0次）。在本题中，匹配
//是指字符串的所有字符匹配整个模式。例如，字符串"aaa"与模式"a.a"和"ab*ac*a"匹配，但与"aa.a"和"ab*a"均不匹配。 
//
// 示例 1: 
//
// 输入:
//s = "aa"
//p = "a"
//输出: false
//解释: "a" 无法匹配 "aa" 整个字符串。
// 
//
// 示例 2: 
//
// 输入:
//s = "aa"
//p = "a*"
//输出: true
//解释: 因为 '*' 代表可以匹配零个或多个前面的那一个元素, 在这里前面的元素就是 'a'。因此，字符串 "aa" 可被视为 'a' 重复了一次。
// 
//
// 示例 3: 
//
// 输入:
//s = "ab"
//p = ".*"
//输出: true
//解释: ".*" 表示可匹配零个或多个（'*'）任意字符（'.'）。
// 
//
// 示例 4: 
//
// 输入:
//s = "aab"
//p = "c*a*b"
//输出: true
//解释: 因为 '*' 表示零个或多个，这里 'c' 为 0 个, 'a' 被重复一次。因此可以匹配字符串 "aab"。
// 
//
// 示例 5: 
//
// 输入:
//s = "mississippi"
//p = "mis*is*p*."
//输出: false 
//
// 
// s 可能为空，且只包含从 a-z 的小写字母。 
// p 可能为空，且只包含从 a-z 的小写字母以及字符 . 和 *，无连续的 '*'。 
// 
//
// 注意：本题与主站 10 题相同：https://leetcode-cn.com/problems/regular-expression-matching/
// 
// Related Topics 递归 字符串 动态规划 👍 342 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 思路1：动态规划
 */
class Solution {
    public boolean isMatch(String s, String p) {
        return solution1(s, p);
    }

    /**
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * <p>
     * #思路
     * 1.定义s的当前位置i和p的当前位置j；
     * 情况1：p的j位置为一个字符，需要单独匹配;
     * -1.stri == strj -> dp[i][j] = dp[i-1][j-1]
     * -2.stri != strj break;
     * <p>
     * 情况2：p的j位置为一个星号，星号匹配零次的情况
     * -1.stri = strj-1;  p的前一个字符和s的最后一个字符匹配；
     * -1.1.dp[i][j] = dp[i][j-2]; 匹配零次的情况
     * -1.2.匹配任意次的情况，直接丢掉s的最后一个元素不用考虑，继续i下一个字符考虑 dp[i][j] = dp[i-1][j];
     * -2.stri != strj-1; p的前一个字符和s的最后一个字符不匹配，可以匹配零次，dp[i][j] = dp[i][j-2]；
     * 情况3：.一定匹配，dp[i][j] = dp[i-1][j-1]
     * #Tip
     * 1.初始设置dp[0][0] = true;
     * 2.j从1开始，考虑上一个元素j-1和i中的匹配关系；
     * 3.注意循环时m，n的边界；
     */
    public boolean solution1(String s, String p) {
        int m = s.length();
        int n = p.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int i = 0; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (p.charAt(j - 1) == '*') {
                    // 前一个元素不匹配或者匹配零次的情况
                    dp[i][j] = dp[i][j - 2];
                    // 匹配多次的情况 这里零次直接忽略掉上一个元素
                    if (match(s, p, i, j - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else {
                    if (match(s, p, i, j)) {
                        dp[i][j] = dp[i - 1][j - 1];
                    }
                }
            }
        }
        return dp[m][n];
    }

    // 这里注意其实是考虑上一个元素的匹配情况
    private boolean match(String s, String p, int i, int j) {
        if (i == 0) {
            return false;
        }
        if (p.charAt(j - 1) == '.') {
            return true;
        }
        return s.charAt(i - 1) == p.charAt(j - 1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
