//给你一个整数 x ，如果 x 是一个回文整数，返回 true ；否则，返回 false 。
//
// 回文数是指正序（从左向右）和倒序（从右向左）读都是一样的整数。例如，121 是回文，而 123 不是。
//
//
//
// 示例 1：
//
//
//输入：x = 121
//输出：true
//
//
// 示例 2：
//
//
//输入：x = -121
//输出：false
//解释：从左向右读, 为 -121 。 从右向左读, 为 121- 。因此它不是一个回文数。
//
//
// 示例 3：
//
//
//输入：x = 10
//输出：false
//解释：从右向左读, 为 01 。因此它不是一个回文数。
//
//
// 示例 4：
//
//
//输入：x = -101
//输出：false
//
//
//
//
// 提示：
//
//
// -2³¹ <= x <= 2³¹ - 1
//
//
//
//
// 进阶：你能不将整数转为字符串来解决这个问题吗？
// Related Topics 数学 👍 1791 👎 0

/**
 * 解法1：反转一半数字
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public boolean isPalindrome(int x) {
        return solution0(x);
    }

    /**
     * 反转一半数字
     * 时间复杂度 O(logn)    其实就是10进制的位数，这里的n指的是数字的大小
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 反转一半数字和原始数字做比较，一半可以避免溢出的问题，终止条件是原始数字<=反转数字
     * 最后需要注意奇数位的问题
     */
    public boolean solution1(int x) {

        // 负数和个位数为0的数（本身不为0）可以直接排除
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revertNum = 0;
        while (x > revertNum) { // 终止条件
            int digit = x % 10;
            revertNum = revertNum * 10 + digit;
            x = x / 10;
        }

        // 这里注意奇数位的问题
        return revertNum == x || revertNum / 10 == x;
    }

    public boolean solution0(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int reverNum = 0;
        while (x > reverNum) {
            int mod = x % 10;
            reverNum = reverNum * 10 + mod;
            x /= 10;
        }

        return x == reverNum || reverNum / 10 == x;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
