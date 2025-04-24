//给定一个包含正整数、加(+)、减(-)、乘(*)、除(/)的算数表达式(括号除外)，计算其结果。 
//
// 表达式仅包含非负整数，+， - ，*，/ 四种运算符和空格 。 整数除法仅保留整数部分。 
//
// 示例 1: 
//
// 输入: "3+2*2"
//输出: 7
// 
//
// 示例 2: 
//
// 输入: " 3/2 "
//输出: 1 
//
// 示例 3: 
//
// 输入: " 3+5 / 2 "
//输出: 5
// 
//
// 说明： 
//
// 
// 你可以假设所给定的表达式都是有效的。 
// 请不要使用内置的库函数 eval。 
// 
// Related Topics 栈 数学 字符串 👍 65 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1：栈
 */
class Solution {
    public int calculate(String s) {
        return solution1(s);
    }

    /**
     * 栈
     * 时间复杂度 O(n)   n表示字符串的长度
     * 空间复杂度 O(n)
     * #思路
     * -- 这个计算器是不包含括号的
     * 定义两个变量num和preSign num表示当前数字，preSign表示当前数字前面的符号；
     * 遇到preSign为+-时将当前数字入栈，乘除优先级高，将前一个元素出栈和当前元素操作后再入栈；
     */
    public int solution1(String s) {
        char preSign = '+';  // 当前数字前的符号
        int num = 0;         // 当前数字

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + c - '0';
            }

            if (!Character.isDigit(s.charAt(i)) && s.charAt(i) != ' ' || i == s.length() - 1) {  // 注意到末尾时也需要加上当前数字

// 这样写数字也会进来，会导致进入defalut，然后zero异常
// if (s.charAt(i) != ' ' || i == s.length() - 1) {

// 这样写会导致判断不到||也就是最后一个元素的情况
//            } else if (s.charAt(i) != ' ' || i == s.length() - 1) {

                switch (preSign) {  // 注意这里是判断数字前一个符号，而不是当前这个符号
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
                }
                preSign = c;
                num = 0;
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
