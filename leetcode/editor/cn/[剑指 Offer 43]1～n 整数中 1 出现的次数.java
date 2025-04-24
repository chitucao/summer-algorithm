//输入一个整数 n ，求1～n这n个整数的十进制表示中1出现的次数。 
//
// 例如，输入12，1～12这些整数中包含1 的数字有1、10、11和12，1一共出现了5次。 
//
// 
//
// 示例 1： 
//
// 
//输入：n = 12
//输出：5
// 
//
// 示例 2： 
//
// 
//输入：n = 13
//输出：6 
//
// 
//
// 限制： 
//
// 
// 1 <= n < 2^31 
// 
//
// 注意：本题与主站 233 题相同：https://leetcode-cn.com/problems/number-of-digit-one/ 
// Related Topics 递归 数学 动态规划 👍 282 👎 0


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
