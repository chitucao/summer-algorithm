//给你一个字符串 s，请你将 s 分割成一些子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。 
//
// 回文串 是正着读和反着读都一样的字符串。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "aab"
//输出：[["a","a","b"],["aa","b"]]
// 
//
// 示例 2： 
//
// 
//输入：s = "a"
//输出：[["a"]]
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 16 
// s 仅由小写英文字母组成 
// 
//
// Related Topics 字符串 动态规划 回溯 👍 1255 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

/**
 * 解法1：回溯+动态规划预处理
 * 解法2：回溯+记忆化搜索
 */
class Solution {
    public List<List<String>> partition(String s) {
        return solution2(s);
    }


    int n;
    boolean[][] dp;
    int[][] dpf;
    List<String> ans;
    List<List<String>> res;

    /**
     * 回溯+动态规划预处理
     * 时间复杂度 O(n * 2^n)  最坏情况下都相等，也就是O(2^n)中拆分情况，而每种情况需要O(n)的复杂度求出答案
     * 空间复杂度 O(n^2)      这里主要是动态规划的复杂度
     * #思路
     * 1.使用动态规划计算出所有回文串的场景放入dp数组，这里注意初始化为true和转移方程，i从后向前遍历；
     * 2.回溯判断出所有的场景；
     */
    public List<List<String>> solution1(String s) {
        n = s.length();
        dp = new boolean[n][n];
        ans = new ArrayList<>();
        res = new ArrayList<>();
        for (int i = 0; i < n; i++) {   // 预处理为true
            Arrays.fill(dp[i], true);
        }

        // 预处理回文串
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1];
            }
        }

        dfs(s, 0);
        return res;
    }

    private void dfs(String s, int i) {
        if (i == n) {
            res.add(new ArrayList<>(ans));  // 注意这里ans是一个引用，所以需要new克隆一下返回
            return;
        }

        for (int j = i; j < n; j++) {
            if (dp[i][j]) {
                ans.add(s.substring(i, j + 1));
                dfs(s, j + 1);
                ans.remove(ans.size() - 1); // 注意return是一直到i对应的j当前遍历
            }
        }
    }

    /**
     * 回溯+记忆化搜索
     * 时间复杂度 O(n * 2^n)  最坏情况下都相等，也就是O(2^n)中拆分情况，而每种情况需要O(n)的复杂度求出答案
     * 空间复杂度 O(n^2)      这里主要是动态规划的复杂度
     * #思路
     * 和上面的思路相同，不过这里不是预处理，类似于延迟加入
     */
    public List<List<String>> solution2(String s) {
        n = s.length();
        dpf = new int[n][n];
        ans = new ArrayList<>();
        res = new ArrayList<>();
        dfs1(s, 0);
        return res;
    }

    private void dfs1(String s, int i) {
        if (i == n) {
            res.add(new ArrayList<>(ans));  // 注意必须是克隆全局引用变量返回
            return;
        }

        for (int j = i; j < n; j++) {
            if (isPalindrome(s, i, j) == 1) {
                ans.add(s.substring(i, j + 1));
                dfs1(s, j + 1);
                ans.remove(ans.size() - 1);
            }
        }
    }

    // 记忆化搜索 0：未处理 1：是回文 -1：不是回文
    private int isPalindrome(String s, int i, int j) {
        if (dpf[i][j] != 0) {
            return dpf[i][j];
        }

        if (i >= j) {
            dpf[i][j] = 1;
        } else if (s.charAt(i) == s.charAt(j)) {
            dpf[i][j] = isPalindrome(s, i + 1, j - 1);    // 递归
        }else{
            dpf[i][j] = -1;
        }

        return dpf[i][j];
    }

}
//leetcode submit region end(Prohibit modification and deletion)
