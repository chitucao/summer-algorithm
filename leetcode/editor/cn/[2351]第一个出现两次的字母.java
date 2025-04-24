//给你一个由小写英文字母组成的字符串 s ，请你找出并返回第一个出现 两次 的字母。
//
// 注意：
//
//
// 如果 a 的 第二次 出现比 b 的 第二次 出现在字符串中的位置更靠前，则认为字母 a 在字母 b 之前出现两次。
// s 包含至少一个出现两次的字母。
//
//
//
//
// 示例 1：
//
// 输入：s = "abccbaacz"
//输出："c"
//解释：
//字母 'a' 在下标 0 、5 和 6 处出现。
//字母 'b' 在下标 1 和 4 处出现。
//字母 'c' 在下标 2 、3 和 7 处出现。
//字母 'z' 在下标 8 处出现。
//字母 'c' 是第一个出现两次的字母，因为在所有字母中，'c' 第二次出现的下标是最小的。
//
//
// 示例 2：
//
// 输入：s = "abcdd"
//输出："d"
//解释：
//只有字母 'd' 出现两次，所以返回 'd' 。
//
//
//
//
// 提示：
//
//
// 2 <= s.length <= 100
// s 由小写英文字母组成
// s 包含至少一个重复字母
//
//
// Related Topics 哈希表 字符串 计数 👍 64 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.HashSet;

/**
 * 解法1：哈希表
 * 解法2：状态压缩
 */
class Solution {
    public char repeatedCharacter(String s) {
        return solution1(s);
    }

    /**
     * 哈希表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public char solution1(String s) {
        HashSet<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!set.add(ch)) {
                return ch;
            }
        }
        return ' ';
    }

    /**
     * 状态压缩
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public char solution2(String s) {
        int mask = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int offset = ch - '0';
            if ((mask & (1 << offset)) != 0) {
                return ch;
            }
            mask |= (1 << offset);
        }
        return ' ';
    }
}
//leetcode submit region end(Prohibit modification and deletion)
