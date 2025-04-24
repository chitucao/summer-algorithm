//给定一个经过编码的字符串，返回它解码后的字符串。
//
// 编码规则为: k[encoded_string]，表示其中方括号内部的 encoded_string 正好重复 k 次。注意 k 保证为正整数。
//
// 你可以认为输入字符串总是有效的；输入字符串中没有额外的空格，且输入的方括号总是符合格式要求的。
//
// 此外，你可以认为原始数据不包含数字，所有的数字只表示重复的次数 k ，例如不会出现像 3a 或 2[4] 的输入。
//
//
//
// 示例 1：
//
//
//输入：s = "3[a]2[bc]"
//输出："aaabcbc"
//
//
// 示例 2：
//
//
//输入：s = "3[a2[c]]"
//输出："accaccacc"
//
//
// 示例 3：
//
//
//输入：s = "2[abc]3[cd]ef"
//输出："abcabccdcdcdef"
//
//
// 示例 4：
//
//
//输入：s = "abc3[cd]xyz"
//输出："abccdcdcdxyz"
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 30
//
// s 由小写英文字母、数字和方括号
// '[]' 组成
// s 保证是一个 有效 的输入。
// s 中所有整数的取值范围为
// [1, 300]
//
//
// Related Topics 栈 递归 字符串 👍 1391 👎 0


import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：辅助栈
 * 解法2：递归
 */
class Solution {
    public String decodeString(String s) {        return solution2(s);
    }

    /**
     * 辅助栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 两个栈，一个存储外层字符串，一个存储内层次数
     */
    public String solution1(String s) {
        int n = s.length();

        int count = 0;
        StringBuilder sb = new StringBuilder();

        Stack<Integer> countStack = new Stack<>();
        Stack<String> strStack = new Stack<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                count = count * 10 + ch - '0';
            } else if (ch == '[') {
                // 这里先将前面的字母入栈，然后将统计数字入栈，记得清空字母和统计数字
                strStack.push(sb.toString());
                sb.delete(0, sb.length());

                countStack.push(count);
                count = 0;
            } else if (ch == ']') {
                StringBuilder temp = new StringBuilder();
                temp.append(strStack.pop());

                int sc = countStack.pop();  // 这里注意pop()不能放在for循环上
                for (int j = 0; j < sc; j++) {
                    temp.append(sb.toString());
                }

                // 这就是当前字符串
                sb = temp;
            } else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)   这里主要是栈的深度
     */
    int i = 0;

    public String solution2(String s) {
        return dfs(s);
    }

    private String dfs(String s) {
        StringBuilder sb = new StringBuilder();
        int count = 0;

        while (i < s.length()) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                count = count * 10 + ch - '0';
            } else if (ch == '[') {
                i++;
                String str = dfs(s);
                for (int j = 0; j < count; j++) {
                    sb.append(str);
                }
                count = 0;  // 这里注意重置count
            } else if (ch == ']') {
                // 注意这里不需要i++，上面会走到，然后走到最下面的i++
                return sb.toString();
            } else {
                sb.append(ch);
            }
            i++;
        }
        return sb.toString();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
