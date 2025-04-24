//给你一个正整数 num ，请你统计并返回 小于或等于 num 且各位数字之和为 偶数 的正整数的数目。
//
// 正整数的 各位数字之和 是其所有位上的对应数字相加的结果。
//
//
//
// 示例 1：
//
//
//输入：num = 4
//输出：2
//解释：
//只有 2 和 4 满足小于等于 4 且各位数字之和为偶数。
//
//
// 示例 2：
//
//
//输入：num = 30
//输出：14
//解释：
//只有 14 个整数满足小于等于 30 且各位数字之和为偶数，分别是：
//2、4、6、8、11、13、15、17、19、20、22、24、26 和 28 。
//
//
//
//
// 提示：
//
//
// 1 <= num <= 1000
//
//
// Related Topics 数学 模拟 👍 70 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：暴力枚举
 */
class Solution {
    public int countEven(int num) {
        return solution1(num);
    }

    /**
     * 暴力枚举
     * 时间复杂度 O(nlogn)
     * 空间复杂度 O(1)
     */
    public int solution1(int num) {
        int ans = 0;
        for (int i = 1; i <= num; i++) {
            int sum = 0;    // 位数和
            int x = i;      // 遍历的每一位数
            while (x != 0) {
                sum += x % 10;
                x /= 10;
            }
            if (sum % 2 == 0) { // 最终sum判断
                ans++;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
