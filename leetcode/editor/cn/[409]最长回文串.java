//给定一个包含大写字母和小写字母的字符串 s ，返回 通过这些字母构造成的 最长的回文串 。
//
// 在构造过程中，请注意 区分大小写 。比如 "Aa" 不能当做一个回文字符串。
//
//
//
// 示例 1:
//
//
//输入:s = "abccccdd"
//输出:7
//解释:
//我们可以构造的最长的回文串是"dccaccd", 它的长度是 7。
//
//
// 示例 2:
//
//
//输入:s = "a"
//输入:1
//
//
// 示例 3:
//
//
//输入:s = "bb"
//输入: 2
//
//
//
//
// 提示:
//
//
// 1 <= s.length <= 2000
// s 只能由小写和/或大写英文字母组成
//
// Related Topics 贪心 哈希表 字符串 👍 392 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：贪心（哈希映射字符统计）
 */
class Solution {
    public int longestPalindrome(String s) {
        return solution1(s);
    }

    /**
     * 贪心（哈希映射字符统计）
     * 时间复杂度 O(n)
     * 空间复杂度 O(M) 字符集的大小52
     */
    public int solution1(String s) {
        int n = s.length();

        int[] charNums = new int[58];
        for (int i = 0; i < n; i++) {
            charNums[s.charAt(i) - 'A']++;
        }

        int ans = 0;

        for (int charNum : charNums) {
            ans += charNum / 2 * 2;
            // 这里只能加一个字符放在中间
            if (charNum % 2 == 1 && ans % 2 == 0) {
                ans++;
            }
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
