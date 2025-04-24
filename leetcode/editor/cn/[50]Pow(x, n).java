//实现 pow(x, n) ，即计算 x 的 n 次幂函数（即，xⁿ ）。 
//
// 
//
// 示例 1： 
//
// 
//输入：x = 2.00000, n = 10
//输出：1024.00000
// 
//
// 示例 2： 
//
// 
//输入：x = 2.10000, n = 3
//输出：9.26100
// 
//
// 示例 3： 
//
// 
//输入：x = 2.00000, n = -2
//输出：0.25000
//解释：2-2 = 1/22 = 1/4 = 0.25
// 
//
// 
//
// 提示： 
//
// 
// -100.0 < x < 100.0 
// -231 <= n <= 231-1 
// -104 <= xⁿ <= 104 
// 
// Related Topics 递归 数学 👍 869 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public double myPow(double x, int n) {
        return solution2(x, n);
    }

    /**
     * 快次幂+递归
     * 时间复杂度 O(log(n))  递归层数
     * 空间复杂度 O(log(n))  递归占用的栈空间
     */
    public double solution1(double x, int n) {
        long N = n;
        return N >= 0 ? quickMul(x, N) : 1.0 / quickMul(x, -N);
    }

    private double quickMul(double x, long N) {
        if (N == 0) {
            return 1.0;
        }
        double y = quickMul(x, N / 2);
        return N % 2 == 0 ? y * y : y * y * x;
    }

    /**
     * 快次幂+迭代
     * 时间复杂度 O(log(n))  每次N/2
     * 空间复杂度 O(1)
     */
    public double solution2(double x, int n) {
        long N = n;
        return N >= 0 ? quickMul2(x, N) : 1.0 / quickMul2(x, -N);
    }

    private double quickMul2(double x, long N) {
        if (N == 0) {
            return 1.0;
        }

        double ans = 1.0;
        double cur = x;

        while (N > 0) {
            if (N % 2 == 1) {
                // 注意这里乘以cur
                ans *= cur;
            }
            cur *= cur;
            N /= 2;
        }
        return ans;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
