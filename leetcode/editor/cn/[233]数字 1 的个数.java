//给定一个整数 n，计算所有小于等于 n 的非负整数中数字 1 出现的个数。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 13
//输出：6
// 
//
// 示例 2： 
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
// 0 <= n <= 10⁹ 
// 
// Related Topics 递归 数学 动态规划 👍 392 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：公式-枚举每一位上1的个数
 */
class Solution {
    public int countDigitOne(int n) {
        return solution1(n);
    }

    /**
     * 公式：枚举每一位上1的个数
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     * #思路
     * 1.套用公式，可以使用100-999推导；
     */
    public int solution1(int n) {
        long mulk = 1;
        int ans = 0;
        for (int k = 0; n >= mulk; k++) {
            ans += (n / (mulk * 10)) * mulk + Math.min(Math.max(n % (mulk * 10) - mulk + 1, 0), mulk);
            mulk *= 10;
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
