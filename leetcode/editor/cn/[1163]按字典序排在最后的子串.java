//给你一个字符串 s ，找出它的所有子串并按字典序排列，返回排在最后的那个子串。
//
//
//
// 示例 1：
//
//
//输入：s = "abab"
//输出："bab"
//解释：我们可以找出 7 个子串 ["a", "ab", "aba", "abab", "b", "ba", "bab"]。按字典序排在最后的子串是
//"bab"。
//
//
// 示例 2：
//
//
//输入：s = "leetcode"
//输出："tcode"
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 4 * 10⁵
// s 仅含有小写英文字符。
//
//
// Related Topics 双指针 字符串 👍 182 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：双指针
 */
class Solution {
    public String lastSubstring(String s) {
        return solution1(s);
    }

    /**
     * 双指针
     * 时间复杂度 O(n) 两个指针都是向右，最多移动n的位置
     * 空间复杂度 O(1)
     */
    public String solution1(String s) {
        int n = s.length();
        int l = 0;
        int r = 1;

        while (r < n) {
            int k = 0;
            while (r + k < n && s.charAt(l + k) == s.charAt(r + k)) {
                k++;
            }
            if (r + k < n && s.charAt(l + k) < s.charAt(r + k)) {
                int tmp = l;
                l = r;
                // l 到 l+k位置的元素都小于r开始的元素，所以取l+k+1，如果 > r+1，就取这个，否则取r+1，因为此时l已经换到r的位置
                r = Math.max(tmp + k + 1, r + 1);
            } else {
                r = r + k + 1;
            }
        }
        return s.substring(l);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
