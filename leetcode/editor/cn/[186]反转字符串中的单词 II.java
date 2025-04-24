//给你一个字符数组 s ，反转其中 单词 的顺序。
//
// 单词 的定义为：单词是一个由非空格字符组成的序列。s 中的单词将会由单个空格分隔。
//
//
//
// 必须设计并实现 原地 解法来解决此问题，即不分配额外的空间。
//
//
//
//
//
// 示例 1：
//
//
//输入：s = ["t","h","e"," ","s","k","y"," ","i","s"," ","b","l","u","e"]
//输出：["b","l","u","e"," ","i","s"," ","s","k","y"," ","t","h","e"]
//
//
// 示例 2：
//
//
//输入：s = ["a"]
//输出：["a"]
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 10⁵
// s[i] 可以是一个英文字母（大写或小写）、数字、或是空格 ' ' 。
// s 中至少存在一个单词
// s 不含前导或尾随空格
// 题目数据保证：s 中的每个单词都由单个空格分隔
//
//
// Related Topics 双指针 字符串 👍 120 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：两次反转
 */
class Solution {
    public void reverseWords(char[] s) {
        solution1(s);
    }

    /**
     * 两次反转
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 先反转整体，再依次翻转每个单词
     */
    public void solution1(char[] s) {
        int n = s.length;
        reverseChars(s, 0, n - 1);
        reverseEachWord(s);
    }

    private void reverseEachWord(char[] s) {
        int n = s.length;

        int start = 0;
        for (int i = 0; i < n; i++) {
            if (s[i] == ' ') {
                reverseChars(s, start, i - 1);
                start = i + 1;
            }
        }

        // 别忘了最后这段
        reverseChars(s, start, n - 1);
    }

    private void reverseChars(char[] s, int l, int r) {
        while (l < r) {
            char lc = s[l];
            char rc = s[r];
            s[l] = rc;
            s[r] = lc;
            l++;
            r--;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
