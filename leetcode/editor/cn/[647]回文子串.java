//给你一个字符串 s ，请你统计并返回这个字符串中 回文子串 的数目。 
//
// 回文字符串 是正着读和倒过来读一样的字符串。 
//
// 子字符串 是字符串中的由连续字符组成的一个序列。 
//
// 具有不同开始位置或结束位置的子串，即使是由相同的字符组成，也会被视作不同的子串。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "abc"
//输出：3
//解释：三个回文子串: "a", "b", "c"
// 
//
// 示例 2： 
//
// 
//输入：s = "aaa"
//输出：6
//解释：6个回文子串: "a", "a", "a", "aa", "aa", "aaa" 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 1000 
// s 由小写英文字母组成 
// 
//
// Related Topics 字符串 动态规划 👍 952 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：中心扩展法
 * 解法2：动态规划（区间长度）
 * 解法3：Manacher 算法
 */
class Solution {
    public int countSubstrings(String s) {
        return solution3(s);
    }

    /**
     * 中心扩展
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 注意中心扩展有奇数和偶数两种情况，一共有2n-1个场景；
     */
    public int solution1(String s) {
        int n = s.length();
        int ans = 0;

        for (int i = 0; i < 2 * n - 1; i++) {
            int l = i / 2;
            int r = l + i % 2;

            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                ans++;
                l--;
                r++;
            }
        }

        return ans;
    }

    /**
     * 动态规划
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * #思路
     * 基于区间长度的动态规划，遍历起点i，记录所有组合；
     */
    public int solution2(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];     // 左右两个点是否满足

        int ans = 0;

        for (int l = 1; l <= n; l++) {
            for (int i = 0; i + l - 1 < n; i++) {
                int j = i + l - 1;
                if (i == j) {   // 一个元素的状态
                    dp[i][j] = true;
                    ans++;
                } else if (l == 2 && s.charAt(i) == s.charAt(j)) {  // 两个元素的情况
                    dp[i][j] = true;
                    ans++;
                } else if (l > 2 && dp[i + 1][j - 1] == true && s.charAt(i) == s.charAt(j)) {   // 动态规划转移
                    dp[i][j] = true;
                    ans++;
                }
            }
        }

        return ans;
    }

    /**
     * Manacher算法  动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * <p>
     * 参考资料  https://www.acwing.com/solution/content/7807/
     * <p>
     * #思路
     * 动态规划记录以i为中心的回文串的半径，维护最大的回文串中心m和半径r
     * dp[i] 表示补充#后s回文串的半径，dp[i]-1表示实际回文串的长度，dp[i]/2表示回文串的组合
     */
    public int solution3(String s) {
        // 字符串填充#，首尾补充特殊字符
        StringBuilder sb = new StringBuilder("$#");
        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));
            sb.append("#");
        }
        int n = sb.length();
        sb.append('!');

        int[] dp = new int[n];

        int ans = 0;
        int mMax = 0;
        int rMax = 0;

        for (int i = 1; i < n; i++) {   // 注意边界，第一个$不纳入计算

            // 注意这里的 j = 2 * mMax -i表示i关于 mMax的对称点，这个值可能会大于现有回文串的半径
            // 如果在最大的回文串内，可以从动态规划数组中查找
            // 位于对称点右侧取rMax - i + 1，位于对称点左侧取dp[2 * mMax - i]
            dp[i] = i <= rMax ? Math.min(rMax - i + 1, dp[2 * mMax - i]) : 1;

            while (sb.charAt(i - dp[i]) == sb.charAt(i + dp[i])) {    // 转移方程
                dp[i]++;
            }

            // 判断是否维护新的回文串中心和半径
            if (i + dp[i] - 1 > rMax) {
                mMax = i;
                rMax = i + dp[i] - 1;
            }

            ans += dp[i] / 2;
        }

        return ans;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
