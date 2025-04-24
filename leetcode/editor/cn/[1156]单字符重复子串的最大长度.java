//如果字符串中的所有字符都相同，那么这个字符串是单字符重复的字符串。
//
// 给你一个字符串 text，你只能交换其中两个字符一次或者什么都不做，然后得到一些单字符重复的子串。返回其中最长的子串的长度。
//
//
//
// 示例 1：
//
// 输入：text = "ababa"
//输出：3
//
//
// 示例 2：
//
// 输入：text = "aaabaaa"
//输出：6
//
//
// 示例 3：
//
// 输入：text = "aaabbaaa"
//输出：4
//
//
// 示例 4：
//
// 输入：text = "aaaaa"
//输出：5
//
//
// 示例 5：
//
// 输入：text = "abcdef"
//输出：1
//
//
//
//
// 提示：
//
//
// 1 <= text.length <= 20000
// text 仅由小写英文字母组成。
//
//
// Related Topics 哈希表 字符串 滑动窗口 👍 138 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：滑动窗口
 */
class Solution {
    public int maxRepOpt1(String text) {
        return solution1(text);
    }

    /**
     * 滑动窗口
     * 时间复杂度 O(n)
     * 空间复杂度 O(c)  字符集的大小
     * #思路
     * 首先统计每个字符的大小，用于判断是否滑动窗口是否达到最大长度，是否需要替换；
     * 然后判断滑动窗口的下下一个位置是否和当前字符相等，能够连接起来，更新滑动窗口的大小；
     */
    public int solution1(String text) {
        int n = text.length();
        Map<Character, Integer> cnt = new HashMap<>();
        for (char c : text.toCharArray()) {
            cnt.put(c, cnt.getOrDefault(c, 0) + 1);
        }

        int res = 0;
        for (int i = 0; i < n;) {
            int j = i;
            // 统计当前区段长度
            while (j < n && text.charAt(j) == text.charAt(i)) {
                j++;
            }
            // int count = j - i;
            // 判断是否未达到最大长度
            // 这一步其实可以去掉，后面的k=j+1,已经增加了一位
            // if (count < cnt.getOrDefault(text.charAt(i), 0) && (i > 0 || j < n)) {
            //     res = Math.max(res, count + 1);
            // }
            // 判断是否可以可以连接左右区段
            int k = j + 1;
            while (k < n && text.charAt(k) == text.charAt(i)) {
                k++;
            }
            // 注意后面的min是用于aaabaaa这种情况，最后一个a进入判断是应该是b的情况
            res = Math.max(res, Math.min(k - i, cnt.getOrDefault(text.charAt(i), 0)));
            i = j;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
