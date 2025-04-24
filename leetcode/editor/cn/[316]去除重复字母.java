//给你一个字符串 s ，请你去除字符串中重复的字母，使得每个字母只出现一次。需保证 返回结果的字典序最小（要求不能打乱其他字符的相对位置）。
//
//
//
// 示例 1：
//
//
//输入：s = "bcabc"
//输出："abc"
//
//
// 示例 2：
//
//
//输入：s = "cbacdcbc"
//输出："acdb"
//
//
//
// 提示：
//
//
// 1 <= s.length <= 10⁴
// s 由小写英文字母组成
//
//
//
//
// 注意：该题与 1081 https://leetcode-cn.com/problems/smallest-subsequence-of-
//distinct-characters 相同
//
// Related Topics 栈 贪心 字符串 单调栈 👍 1092 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：单调栈
 */
class Solution {
    public String removeDuplicateLetters(String s) {
        return solution1(s);
    }

    /**
     * 单调栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(|∑|26) 字符集大小
     */
    public String solution1(String s) {
        int n = s.length();

        // 记录当前字符是否出现在单调栈中，因为不能重复出现并且改变相对位置，所以已经加了就不能再加了
        boolean[] visited = new boolean[26];

        // 记录每个字符出现的次数，在移除栈顶元素的时候使用，如果遍历到后面没有该元素了，就不能移除了
        int[] num = new int[26];
        for (int i = 0; i < n; i++) {
            num[s.charAt(i) - 'a']++;
        }

        // 作为栈，递增，操作末尾
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (!visited[ch - 'a']) {
                // 添加前将所以前面大于该元素的，并且还没有处理的元素删除掉
                // 注意这里要加上判断sb不能为空
                while (sb.length() > 0 && sb.charAt(sb.length() - 1) > ch) {
                    // 保证后面还有该元素的情况下才能删除
                    if (num[sb.charAt(sb.length() - 1) - 'a'] > 0) {
                        visited[sb.charAt(sb.length() - 1) - 'a'] = false;
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        break;
                    }
                }
                sb.append(ch);
                visited[ch - 'a'] = true;
            }
            num[ch - 'a']--;
        }
        return sb.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
