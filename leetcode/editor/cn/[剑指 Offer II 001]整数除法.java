//给定两个整数 a 和 b ，求它们的除法的商 a/b ，要求不得使用乘号 '*'、除号 '/' 以及求余符号 '%' 。 
//
// 
//
// 注意： 
//
// 
// 整数除法的结果应当截去（truncate）其小数部分，例如：truncate(8.345) = 8 以及 truncate(-2.7335) = -2 
// 假设我们的环境只能存储 32 位有符号整数，其数值范围是 [−2³¹, 2³¹−1]。本题中，如果除法结果溢出，则返回 231 − 1 
// 
//
// 
//
// 示例 1： 
//
// 
//输入：a = 15, b = 2
//输出：7
//解释：15/2 = truncate(7.5) = 7
// 
//
// 示例 2： 
//
// 
//输入：a = 7, b = -3
//输出：-2
//解释：7/-3 = truncate(-2.33333..) = -2 
//
// 示例 3： 
//
// 
//输入：a = 0, b = 1
//输出：0 
//
// 示例 4： 
//
// 
//输入：a = 1, b = 1
//输出：1 
//
// 
//
// 提示: 
//
// 
// -2³¹ <= a, b <= 2³¹ - 1 
// b != 0 
// 
//
// 
//
// 注意：本题与主站 29 题相同：https://leetcode-cn.com/problems/divide-two-integers/ 
//
// 
// Related Topics 位运算 数学 👍 79 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：位运算
 */
class Solution {
    public int divide(int a, int b) {
        return solution1(a, b);
    }


    /**
     * 位运算
     * #思路
     * 1.先判断溢出的唯一一种情况；
     * 2.判断两种特殊情况；
     * 3.转换成负数进行计算，避免溢出；
     * 4.位运算计算出最大shift；
     * 5.遍历最大shift，找到依次最小的shift；
     */
    private static final int BOUND = Integer.MIN_VALUE >> 1;

    public int solution1(int dividend, int divisor) {
        // 唯一的整数溢出情况
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // 两种特殊情况
        if (dividend == 0 || divisor == 1) {
            return dividend;
        } else if (divisor == -1) {
            return -dividend;
        }

        // 将除数和被除数都转换成负数进行计算，防止溢出
        int negative = 2;
        if (dividend > 0) {
            negative--;
            dividend = -dividend;
        }
        if (divisor > 0) {
            negative--;
            divisor = -divisor;
        }

        int result = divideCore(dividend, divisor);
        return negative == 1 ? -result : result;
    }

    private int divideCore(int dividend, int divisor) {
        if (dividend == divisor) {
            return 1;
        }

        // 计算逻辑
        int result = 0;
        // 计算位运算的最大距离
        int shift = getMaxShift(divisor, dividend);
        System.out.println(shift);

        while (dividend <= divisor) {
            while (dividend > (divisor << shift)) {
                shift--;
            }
            dividend -= (divisor << shift);
            result += (1 << shift);
        }
        return result;
    }

    /**
     * 获取当前的最大位偏移距离
     *
     * @param num 被除数
     * @param min 除数
     * @return
     */
    private int getMaxShift(int num, int min) {
        int shift = 0;
        int temp = num;
        while (temp > min && temp >= BOUND) {
            temp = temp << 1;
            shift++;
        }
        return shift;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
