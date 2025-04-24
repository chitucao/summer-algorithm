//给定一个整数 n ，返回 n! 结果中尾随零的数量。 
//
// 提示 n! = n * (n - 1) * (n - 2) * ... * 3 * 2 * 1 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 3
//输出：0
//解释：3! = 6 ，不含尾随 0
// 
//
// 示例 2： 
//
// 
//输入：n = 5
//输出：1
//解释：5! = 120 ，有一个尾随 0
// 
//
// 示例 3： 
//
// 
//输入：n = 0
//输出：0
// 
//
// 
//
// 提示： 
//
// 
// 0 <= n <= 10⁴ 
// 
//
// 
//
// 进阶：你可以设计并实现对数时间复杂度的算法来解决此问题吗？ 
// Related Topics 数学 👍 547 👎 0

import java.math.BigInteger;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：模拟计算
 * 解法2：计算因子5
 */
class Solution {
    public int trailingZeroes(int n) {
        return solution3(n);
    }

    /**
     * 模拟
     * 时间复杂度 低于O(n^2)
     * #思路
     * 1.使用bigInteger相乘后取得乘积，然后对10取模计算0的个数
     */
//    public int solution1(int n) {
//        BigInteger multi = BigInteger.ONE;
//        for (int i = 2; i <= n; i++) {
//            multi = multi.multiply(BigInteger.valueOf(i));
//        }
//
//        int zeroCount = 0;
//        while (multi.mod(BigInteger.TEN).equals(BigInteger.ZERO)) {
//            zeroCount++;
//            multi /= BigInteger.TEN;
//        }
//        return zeroCount;
//    }

    /**
     * 计算因子5
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     */
    public int solution2(int n) {
        int zeroCount = 0;
        for (int i = 5; i <= n; i += 5) {
            int powerOf5 = 5;
            while (i % powerOf5 == 0) {
                zeroCount++;
                powerOf5 *= 5;
            }
        }
        return zeroCount;
    }

    /**
     * 高效计算因子5
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     */
    public int solution3(int n) {
        int zeroCount = 0;
        while (n > 0) {
            n /= 5;
            zeroCount += n;
        }
        return zeroCount;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
