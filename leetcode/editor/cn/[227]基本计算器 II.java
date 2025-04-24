//给你一个字符串表达式 s ，请你实现一个基本计算器来计算并返回它的值。 
//
// 整数除法仅保留整数部分。 
//
// 你可以假设给定的表达式总是有效的。所有中间结果将在 [-2³¹, 2³¹ - 1] 的范围内。 
//
// 注意：不允许使用任何将字符串作为数学表达式计算的内置函数，比如 eval() 。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "3+2*2"
//输出：7
// 
//
// 示例 2： 
//
// 
//输入：s = " 3/2 "
//输出：1
// 
//
// 示例 3： 
//
// 
//输入：s = " 3+5 / 2 "
//输出：5
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s.length <= 3 * 10⁵ 
// s 由整数和算符 ('+', '-', '*', '/') 组成，中间由一些空格隔开 
// s 表示一个 有效表达式 
// 表达式中的所有整数都是非负整数，且在范围 [0, 2³¹ - 1] 内 
// 题目数据保证答案是一个 32-bit 整数 
// 
// Related Topics 栈 数学 字符串 👍 543 👎 0


import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：栈
 */
class Solution {
    public int calculate(String s) {
        return solution1(s);
    }

    /**
     * 栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 定义num表示当前数字的大小，定义preSign表示当前元素前面的符号；
     * 当遇到当前数字前面有乘号时，当前数字和栈顶元素直接进行计算后放入栈顶；
     * 最后遍历栈，将所有元素相加；
     */
    public int solution1(String s) {
        int n = s.length();

        Stack<Integer> stack = new Stack<>();

        char preSign = '+';  // 当前元素前符号，初始化为'+'
        int num = 0;  // 当前数字

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            // 计算当前数字
            if (Character.isDigit(ch)) {
                num = num * 10 + ch - '0';
            }

// 这样写数字也会进来，会导致进入defalut，然后zero异常
// if (s.charAt(i) != ' ' || i == s.length() - 1) {

// 这样写会导致判断不到||也就是最后一个元素的情况
// } else if (s.charAt(i) != ' ' || i == s.length() - 1) {

            // 当前为符号位（延迟一位）或者为最后一位时，执行入栈或者计算入栈操作
            if (!Character.isDigit(ch) && ch != ' ' || i == n - 1) {
                switch (preSign) {
                    case '+':
                        stack.push(num);
                        break;
                    case '-':
                        stack.push(-num);
                        break;
                    case '*':
                        stack.push(stack.pop() * num);
                        break;
                    default:
                        stack.push(stack.pop() / num);
                        break;
                }
                preSign = ch;   // 更新符号位
                num = 0;    // 符号位执行数字清零
            }
        }

        int ans = 0;
        while (!stack.isEmpty()) {
            ans += stack.pop();
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
