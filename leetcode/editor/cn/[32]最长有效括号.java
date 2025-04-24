//给你一个只包含 '(' 和 ')' 的字符串，找出最长有效（格式正确且连续）括号子串的长度。
//
//
//
//
//
// 示例 1：
//
//
//输入：s = "(()"
//输出：2
//解释：最长有效括号子串是 "()"
//
//
// 示例 2：
//
//
//输入：s = ")()())"
//输出：4
//解释：最长有效括号子串是 "()()"
//
//
// 示例 3：
//
//
//输入：s = ""
//输出：0
//
//
//
//
// 提示：
//
//
// 0 <= s.length <= 3 * 10⁴
// s[i] 为 '(' 或 ')'
//
//
//
// Related Topics 栈 字符串 动态规划 👍 1539 👎 0


import java.util.Stack;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：栈
 * 解法3：左右计数器双重遍历
 */
class Solution {
    public int longestValidParentheses(String s) {
        return solution0(s);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * 思路：每走两步统计一下长度，只统计末尾是')'的状态，用一个数组dp来统计总长度,有以下两种情况
     * 1.如果i为')'，i-1为'(',dp[i] = dp[i-2]+2，注意临界条件
     * 2.如果i和i-1都为')'，并且s[i - dp[i-1] -1] = '(',s[i] = dp[i-1]+dp[i - dp[i-1] -2] + 2,注意临界条件
     */
    public int solution1(String s) {
        int n = s.length();

        int[] dp = new int[n];

        int ans = 0;

        for (int i = 1; i < n; i++) {   // 从1开始
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i] = (i >= 2 ? dp[i - 2] : 0) + 2;
                } else if (s.charAt(i - 1) == ')' && i - dp[i - 1] > 0 && s.charAt(i - dp[i - 1] - 1) == '(') { // 注意左边界
                    dp[i] = dp[i - 1] + (i - dp[i - 1] >= 2 ? dp[i - dp[i - 1] - 2] : 0) + 2;   // 注意这里的dp[i-1]没有统计到左边的那个括号，没有问题的
                }
                ans = Math.max(dp[i], ans);
            }
        }
        return ans;
    }

    /**
     * 栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * 思路：栈底存放第一个未被匹配的')'的下标，如果第一次存的是'('，就放-1
     * 1.如果是'(',直接放入
     * 2.如果是')'，这个时候统计最大长度，pop栈中的元素进行匹配更新最大值
     */
    public int solution2(String s) {
        int maxans = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1); // 初始化栈底右括号的位置为-1
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else if (s.charAt(i) == ')') {
                stack.pop();    // 无论怎样先pop一下
                // 为空时存放第一个右括号
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxans = Math.max(maxans, i - stack.peek());
                }
            }
        }
        return maxans;
    }

    /**
     * 左右计数器双重遍历
     * 思路：分别从左向右和从右向左遍历记录两个括号的数量，相等时统计最大长度，注意清零的判断条件
     * <p>
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution3(String s) {
        int left = 0;
        int right = 0;
        int maxans = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            if (left == right) {
                maxans = Math.max(maxans, 2 * left);
            } else if (right > left) {
                left = right = 0;
            }
        }
        left = right = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }
            if (left == right) {
                maxans = Math.max(maxans, 2 * left);
            } else if (left > right) {
                left = right = 0;
            }
        }
        return maxans;
    }


    public int solution0(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        int n = s.length();
        int lcount = 0;
        int rcount = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                lcount++;
            } else {
                rcount++;
            }
            if (lcount == rcount) {
                ans = Math.max(ans, 2 * lcount);
            } else if (rcount > lcount) {
                lcount = rcount = 0;
            }
        }
        lcount = rcount = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                lcount++;
            } else {
                rcount++;
            }
            if (lcount == rcount) {
                ans = Math.max(ans, 2 * lcount);
            } else if (lcount > rcount) {
                lcount = rcount = 0;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
