//给定一个字符串 s ，请你找出其中不含有重复字符的 最长子串 的长度。
//
//
//
// 示例 1:
//
//
//输入: s = "abcabcbb"
//输出: 3
//解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
//
//
// 示例 2:
//
//
//输入: s = "bbbbb"
//输出: 1
//解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
//
//
// 示例 3:
//
//
//输入: s = "pwwkew"
//输出: 3
//解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
//     请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
//
//
// 示例 4:
//
//
//输入: s = ""
//输出: 0
//
//
//
//
// 提示：
//
//
// 0 <= s.length <= 5 * 10⁴
// s 由英文字母、数字、符号和空格组成
//
// Related Topics 哈希表 字符串 滑动窗口 👍 6103 👎 0


import cn.hutool.core.lang.hash.Hash;

import java.util.HashSet;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：滑动窗口
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        return solution0(s);
    }

    /**
     * 滑动窗口
     * 时间复杂度 O(n) n表示字符串s的长度，最终i和rk都走完n的举例
     * 空间复杂度 O(\Sigma)  也就是字符集的长度 字母、数字、符号、空格
     * <p>
     * #思路
     * 双指针+哈希集合判重
     * 左指针向后遍历每次+1，右边指针在不包含重复元素的时候+1，使用hashset判重
     */
    public int solution1(String s) {
        HashSet<Character> occ = new HashSet<>();
        int n = s.length();

        int ans = 0; // 结果
        int rk = -1; // 右边指针初始化为0，注意不能为1，有空字符串的情况

        for (int i = 0; i < n; i++) {
            // 每次移动，判重去掉左边一个元素
            if (i > 0) {
                occ.remove(s.charAt(i - 1));
            }
            // 右边指针移动到没有重复元素的位置
            while (rk + 1 < n && !occ.contains(s.charAt(rk + 1))) {
                rk++;
                occ.add(s.charAt(rk));  // 加入判重，这里直接判断rk
            }
            ans = Math.max(ans, rk - i + 1);
        }
        return ans;
    }

    public int solution0(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        int n = s.length();
        int rk = -1;
        HashSet<Character> set = new HashSet<>();
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                set.remove(s.charAt(i - 1));
            }
            while (rk + 1 < n && !set.contains(s.charAt(rk + 1))) {
                rk++;
                set.add(s.charAt(rk));
            }
            ans = Math.max(ans, rk - i + 1);
        }
        return ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
