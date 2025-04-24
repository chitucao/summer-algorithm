//实现一个基本的计算器来计算简单的表达式字符串。 
//
// 表达式字符串只包含非负整数，算符 +、-、*、/ ，左括号 ( 和右括号 ) 。整数除法需要 向下截断 。 
//
// 你可以假定给定的表达式总是有效的。所有的中间结果的范围为 [-2³¹, 2³¹ - 1] 。 
//
// 
//
// 示例 1： 
//
// 
//输入：s = "1+1"
//输出：2
// 
//
// 示例 2： 
//
// 
//输入：s = "6-4/2"
//输出：4
// 
//
// 示例 3： 
//
// 
//输入：s = "2*(5+5*2)/3+(6/2+8)"
//输出：21
// 
//
// 示例 4： 
//
// 
//输入：s = "(2+6*3+5-(3*14/7+2)*5)+3"
//输出：-12
// 
//
// 示例 5： 
//
// 
//输入：s = "0"
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 1 <= s <= 10⁴ 
// s 由整数、'+'、'-'、'*'、'/'、'(' 和 ')' 组成 
// s 是一个 有效的 表达式 
// 
//
// 
//
// 进阶：你可以在不使用内置库函数的情况下解决此问题吗？ 
// Related Topics 栈 递归 数学 字符串 👍 108 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1 x2：栈+递归
 */
class Solution {
    public int calculate(String s) {
        return solution0(s);
    }

    /**
     * 栈+递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 定义全局变量 preSign、num
     * 局部变量 res
     * 注意这里的i有两种处理，全局的或者局部的，对应两种递归方法；
     * 定义num变量表示当前数字，定义preSign表示前一个符号；
     * 遇到符号时，进行入栈或者计算入栈操作；
     * 遇到括号时，进行递归调用，当作一个整体，将结果赋值给当前数字；
     * 这里的关键是遇到括号时的递归操作，边界判断
     */
    public int solution1(String s) {
        int n = s.length();

        Stack<Integer> stack = new Stack<>();
        char preSign = '+';
        int num = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                num = num * 10 + ch - '0';
            }

            // 遇到左括号时的递归操作
            if (ch == '(') {
                int countBra = 1;  // 括号计数
                int j = i + 1;

                while (countBra != 0) {
                    char chj = s.charAt(j);
                    if (chj == '(') {
                        countBra++;
                    }
                    if (chj == ')') {
                        countBra--;
                    }
                    j++;
                }
                // 注意最后又加了一次，所以这里i刚好是括号后一位
                num = solution1(s.substring(i + 1, j - 1));
                i = j - 1;
            }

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
                    case '/':
                        stack.push(stack.pop() / num);
                        break;
                }
                num = 0;
                preSign = ch;
            }
        }

        int ans = 0;
        while (!stack.isEmpty()) {
            ans += stack.pop();
        }
        return ans;
    }

    /**
     * 栈+递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 主要是这里递归的入口和出口和上面处理方式的差异；
     * 定义全局变量 preSign、num、i
     * 局部变量 res
     */
    private int i = 0;

    public int solution2(String s) {
        int n = s.length();

        Stack<Integer> stack = new Stack<>();
        char preSign = '+';
        int num = 0;

        for (; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                num = num * 10 + ch - '0';
            }

            // 主过程进入递归
            // 出现左括号进入递归
            if (ch == '(') {
                i++;    // 这个要跳过，递归时进入的是下一个位置
                num = solution2(s);
            }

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
                    case '/':
                        stack.push(stack.pop() / num);
                        break;
                }
                num = 0;
                preSign = ch;

                // 子过程结束递归
                // 出现右括号结束递归，这时候会跳出循环计算出当前括号内所有元素的值返回
                if (ch == ')') {
                    break;  // 当前这次不用i++
                }
            }
        }

        int ans = 0;
        while (!stack.isEmpty()) {
            ans += stack.pop();
        }
        return ans;
    }

    public int solution0(String s) {
        int n = s.length();

        Stack<Integer> stack = new Stack<>();

        char preSign = '+';
        int num = 0;

        for (; i < n; i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                num = num * 10 + ch - '0';
            }

            if (ch == '(') {
                i++;
                num = solution0(s);
            }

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
                    case '/':
                        stack.push(stack.pop() / num);
                        break;
                }
                preSign = ch;
                num = 0;

                if (ch == ')') {
                    break;
                }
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
