//给你一个非负整数 x ，计算并返回 x 的 算术平方根 。 
//
// 由于返回类型是整数，结果只保留 整数部分 ，小数部分将被 舍去 。 
//
// 注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。 
//
// 
//
// 示例 1： 
//
// 
//输入：x = 4
//输出：2
// 
//
// 示例 2： 
//
// 
//输入：x = 8
//输出：2
//解释：8 的算术平方根是 2.82842..., 由于返回类型是整数，小数部分将被舍去。
// 
//
// 
//
// 提示： 
//
// 
// 0 <= x <= 2³¹ - 1 
// 
// Related Topics 数学 二分查找 👍 882 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：带入换底公式 袖珍计算器
 * 解法2：二分查找
 * 解法3：牛顿快速迭代
 */
class Solution {
    public int mySqrt(int x) {
        return solution3(x);
    }

    /**
     * 袖珍计算器法
     * 时间复杂度 O(1)   可以认为内置函数很快
     * 空间复杂度 O(1)
     * #思路
     * 换底公式 Math.exp(1/2 * Math.log(x))
     * 浮点数计算存在误差，所以需要判断ans+1是否也合适
     */
    public int solution1(int x) {
        if (x == 0) {
            return 0;
        }
        int ans = (int) Math.exp(0.5 * Math.log(x));
        return (long) (ans + 1) * (ans + 1) <= x ? ans + 1 : ans;
    }

    /**
     * 普通二分查找
     * 时间复杂度 O(log(x))
     * 空间复杂度 O(1)
     */
    public int solution2(int x) {
        if (x == 0) {
            return 0;
        }
        int l = 0;
        int r = x;
        int ans = -1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if ((long) mid * mid <= x) {
                l = mid + 1;
                ans = mid;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

    /**
     * 牛顿迭代
     * 时间复杂度 O(log(x))  二次收敛的，相对于二分查找更快
     * 空间复杂度 O(1)
     */
    public int solution3(int x) {
        if (x == 0) {
            return 0;
        }

        double C = x, x0 = x;
        while (true) {
            double xi = 0.5 * (x0 + C / x0);
            if (Math.abs(x0 - xi) < 1e-7) {
                break;
            }
            x0 = xi;
        }
        return (int) x0;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
