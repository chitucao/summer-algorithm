//给定两个字符串 s 和 t ，如果它们的编辑距离为 1 ，则返回 true ，否则返回 false 。 
//
// 字符串 s 和字符串 t 之间满足编辑距离等于 1 有三种可能的情形： 
//
// 
// 往 s 中插入 恰好一个 字符得到 t 
// 从 s 中删除 恰好一个 字符得到 t 
// 在 s 中用 一个不同的字符 替换 恰好一个 字符得到 t 
// 
//
// 
//
// 示例 1： 
//
// 
//输入: s = "ab", t = "acb"
//输出: true
//解释: 可以将 'c' 插入字符串 s 来得到 t。
// 
//
// 示例 2: 
//
// 
//输入: s = "cab", t = "ad"
//输出: false
//解释: 无法通过 1 步操作使 s 变为 t。 
//
// 
//
// 提示: 
//
// 
// 0 <= s.length, t.length <= 10⁴ 
// s 和 t 由小写字母，大写字母和数字组成 
// 
//
// Related Topics 双指针 字符串 👍 153 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean isOneEditDistance(String s, String t) {
        return solution1(s, t);
    }

    /**
     * 枚举
     * 
     */
    public boolean solution1(String s, String t) {
        int ns = s.length();
        int nt = t.length();

        // 这里保证比较时，短的放在前面
        if (ns > nt) {
            return solution1(t, s);
        }

        // 长度相差大于1
        if (nt - ns > 1) {
            return false;
        }

        for (int i = 0; i < ns; i++) {
            if (s.charAt(i) != t.charAt(i)) {
                if (ns == nt) {
                    return s.substring(i + 1).equals(t.substring(i + 1));
                } else {
                    return s.substring(i).equals(t.substring(i + 1));
                }
            }
        }

        // 走到这里说明完全相等，要求长度差距为1才有1的编辑距离
        return ns + 1 == nt;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
