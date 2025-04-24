//给你一个字符串表达式 s ，请你实现一个基本计算器来计算并返回它的值。
//
//
//
// 示例 1：
//
//
//输入：s = "1 + 1"
//输出：2
//
//
// 示例 2：
//
//
//输入：s = " 2-1 + 2 "
//输出：3
//
//
// 示例 3：
//
//
//输入：s = "(1+(4+5+2)-3)+(6+8)"
//输出：23
//
//
//
//
// 提示：
//
//
// 1 <= s.length <= 3 * 10⁵
// s 由数字、'+'、'-'、'('、')'、和 ' ' 组成
// s 表示一个有效的表达式
//
// Related Topics 栈 递归 数学 字符串 👍 655 👎 0


import sun.security.util.Length;

import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：栈
 * <p>
 * #Plus
 * 牛客 表达式求值 https://www.nowcoder.com/practice/c215ba61c8b1443b996351df929dc4d4
 * solution2  栈+递归
 *
 * @other 224、227、772、770
 */
class Solution {
    public int calculate(String s) {
        return solution0(s);
    }

    /**
     * 栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 判断场景 数字、符号、括号（分左右）
     * 定义sign变量表示当前符号，定义ans变量表示结果，定义num局部变量表示当前数字;
     * 当遇到左括号时，将当前结果入栈，括号内的计算结果入栈；
     * 当遇到右括号时，将内部计算结果出栈，乘以入栈前的符号，并加上当前结果；
     * <p>
     * 加减的时候不需要全局的num变量，直接用ans记录
     * <p>
     * (1+(4+5+2)-3)+(6+8)
     */
    public int solution1(String s) {
        Stack<Integer> stack = new Stack<>();

        int sign = 1;   // 当前符号
        int ans = 0;    // 当前结果

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // 数字的时候继续向后，找出数字的最大值
            if (Character.isDigit(c)) {
                // 注意这里拼接数的逻辑，从num-'0'开始，判断i+1，while循环中++i
                int num = c - '0';
                while (i + 1 < s.length() && Character.isDigit(s.charAt(i + 1))) {
                    num = num * 10 + (s.charAt(++i) - '0');
                }
                ans = ans + sign * num;

            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                stack.push(ans);    // 外部结果
                ans = 0;            // 重置括号内的结果

                stack.push(sign);   // +(括号左边的符号
                sign = 1;           // 重置括号内的符号
            } else if (c == ')') {
                // 这里先计算括号内的值，然后加上括号外的值
                ans = ans * stack.pop() + stack.pop();
            }
        }
        return ans;
    }

    public int solution0(String s) {
        int n = s.length();
        int sign = 1;
        int ans = 0;

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int num = c - '0';
                while (i + 1 < n && Character.isDigit(s.charAt(i + 1))) {
                    num = num * 10 + s.charAt(i + 1) - '0';
                    i++;
                }
                ans = ans + sign * num;
            } else if (c == '+') {
                sign = 1;
            } else if (c == '-') {
                sign = -1;
            } else if (c == '(') {
                stack.push(ans);
                ans = 0;

                stack.push(sign);
                sign = 1;
            } else if (c == ')') {
                ans = ans * stack.pop() + stack.pop();
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
