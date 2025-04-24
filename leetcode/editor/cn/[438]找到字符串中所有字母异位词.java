//给定两个字符串 s 和 p，找到 s 中所有 p 的 异位词 的子串，返回这些子串的起始索引。不考虑答案输出的顺序。
//
// 异位词 指由相同字母重排列形成的字符串（包括相同的字符串）。
//
//
//
// 示例 1:
//
//
//输入: s = "cbaebabacd", p = "abc"
//输出: [0,6]
//解释:
//起始索引等于 0 的子串是 "cba", 它是 "abc" 的异位词。
//起始索引等于 6 的子串是 "bac", 它是 "abc" 的异位词。
//
//
// 示例 2:
//
//
//输入: s = "abab", p = "ab"
//输出: [0,1,2]
//解释:
//起始索引等于 0 的子串是 "ab", 它是 "ab" 的异位词。
//起始索引等于 1 的子串是 "ba", 它是 "ab" 的异位词。
//起始索引等于 2 的子串是 "ab", 它是 "ab" 的异位词。
//
//
//
//
// 提示:
//
//
// 1 <= s.length, p.length <= 3 * 10⁴
// s 和 p 仅包含小写字母
//
//
// Related Topics 哈希表 字符串 滑动窗口 👍 1068 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * 解法1：滑动窗口（比较数组）
 * 解法2：滑动窗口优化（diff统计）
 */
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        return solution2(s, p);
    }

    /**
     * 滑动窗口 数组比较
     * 时间复杂度 O(n + (m-n) * 字符集)     初始化滑动窗口O(n)，遍历比较是否相等 O(m-n)*字符集
     * 空间复杂度 O(字符集)
     */
    public List<Integer> solution1(String s, String p) {
        List<Integer> res = new ArrayList<>();

        int sLen = s.length();
        int pLen = p.length();
        if (sLen < pLen) {
            return res;
        }

        int[] sc = new int[26];
        int[] pc = new int[26];

        // 初始化滑动窗口
        for (int i = 0; i < pLen; i++) {
            ++sc[s.charAt(i) - 'a'];
            ++pc[p.charAt(i) - 'a'];
        }

        if (Arrays.equals(sc, pc)) {
            res.add(0);
        }

        // 移动滑动窗口，只需要统计sc就可以了，减去开头，增加末尾
        for (int i = 0; i < sLen - pLen; i++) {
            --sc[s.charAt(i) - 'a'];
            ++sc[s.charAt(i + pLen) - 'a'];

            if (Arrays.equals(sc, pc)) {
                res.add(i + 1);
            }
        }

        return res;
    }

    /**
     * 滑动窗口 diff统计
     * 时间复杂度 O(m + n + 字符集) 统计p O(n)，初始化滑动窗口O(n)，统计差异O(字符集)，滑动窗口移动 O(m-n)
     * 空间复杂度 O(字符集)
     */
    public List<Integer> solution2(String s, String p) {
        List<Integer> res = new ArrayList<>();

        int sLen = s.length();
        int pLen = p.length();
        if (sLen < pLen) {
            return res;
        }

        int[] count = new int[26];
        for (int i = 0; i < pLen; i++) {
            ++count[s.charAt(i) - 'a'];
            --count[p.charAt(i) - 'a'];
        }

        int diff = 0;
        for (int i = 0; i < 26; i++) {
            if (count[i] != 0) {
                diff++;
            }
        }

        if (diff == 0) {
            res.add(0);
        }

        for (int i = 0; i < sLen - pLen; i++) {

            // 这里删除第i个元素，count为1的时候减去差异，count为0或者更小，只需要增加一次差异
            if (count[s.charAt(i) - 'a'] == 1) {
                diff--;
            } else if (count[s.charAt(i) - 'a'] == 0) {
                diff++;
            }
            count[s.charAt(i) - 'a']--;

            // 这里增加第i+pLen个元素，count为-1的时候减去差异，count为0或者更大，只需要增加一次差异
            if (count[s.charAt(i + pLen) - 'a'] == -1) {
                diff--;
            } else if (count[s.charAt(i + pLen) - 'a'] == 0) {
                diff++;
            }
            count[s.charAt(i + pLen) - 'a']++;

            if (diff == 0) {
                res.add(i + 1);
            }
        }

        return res;

    }

}
//leetcode submit region end(Prohibit modification and deletion)
