//请实现一个函数，把字符串 s 中的每个空格替换成"%20"。
//
//
//
// 示例 1：
//
// 输入：s = "We are happy."
//输出："We%20are%20happy."
//
//
//
// 限制：
//
// 0 <= s 的长度 <= 10000
// Related Topics 字符串 👍 217 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：内置函数顺序构建
 * 解法2：字符数组
 */
class Solution {
    public String replaceSpace(String s) {
        return solution2(s);
    }

    /**
     * 内置函数顺序构建
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution1(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                sb.append("%20");
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * 字符数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public String solution2(String s) {
        int n = s.length();
        char[] chars = new char[n * 3];
        int idx = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                chars[idx++] = '%';
                chars[idx++] = '2';
                chars[idx++] = '0';
            } else {
                chars[idx++] = ch;
            }
        }
        return new String(chars, 0, idx);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
