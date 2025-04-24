//你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上
//被小偷闯入，系统会自动报警。
//
// 给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。
//
//
//
// 示例 1：
//
//
//输入：[1,2,3,1]
//输出：4
//解释：偷窃 1 号房屋 (金额 = 1) ，然后偷窃 3 号房屋 (金额 = 3)。
//     偷窃到的最高金额 = 1 + 3 = 4 。
//
// 示例 2：
//
//
//输入：[2,7,9,3,1]
//输出：12
//解释：偷窃 1 号房屋 (金额 = 2), 偷窃 3 号房屋 (金额 = 9)，接着偷窃 5 号房屋 (金额 = 1)。
//     偷窃到的最高金额 = 2 + 9 + 1 = 12 。
//
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 100
// 0 <= nums[i] <= 400
//
// Related Topics 数组 动态规划 👍 1877 👎 0


import java.util.Arrays;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：滚动数组
 */
class Solution {
    public int rob(int[] nums) {
        return solution0(nums);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.偷窃第k个房屋，就是dp[k-2] + dp[k];
     * 2.不偷窃k个房屋，就是dp[k-1];
     * 3.动态规划转移方程   dp[k] = max(dp[k-1],dp[k-2]+dp[k])
     * 4.特殊情况
     * -a.n=1 nums[0];
     * -b.n=2 max(nums[0],nums[1]);
     */
    public int solution1(int[] nums) {

        if (nums == null || nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return nums[0];
        }

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], (dp[i - 2] + nums[i]));
        }
        return dp[nums.length - 1];
    }

    /**
     * 滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.首先初始化滚动的两个元素first、second；
     * 2.然后根据公式滚动 second = Math.max(second, first + nums[i]);
     */
    public int solution2(int[] nums) {

        if (nums == null || nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return nums[0];
        }

        int n = nums.length;

        int first = nums[0];
        int second = Math.max(nums[0], nums[1]);

        // sencond的临时记录，转移给first
        int temp;

        // 这里是从2~n的
        for (int i = 2; i < n; i++) {
            temp = second;  // 2个数，先更新后面的，所以要先把second保存起来后面给first
            second = Math.max(second, first + nums[i]);
            first = temp;
        }
        return second;  // 最后返回的是second
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }
        if (n == 2) {
            return Math.max(nums[0], nums[1]);
        }

        int first = nums[0];
        int second = Math.max(nums[0], nums[1]);

        int temp;
        for (int i = 2; i < n; i++) {
            temp = second;
            second = Math.max(second, first + nums[i]);
            first = temp;
        }
        return second;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
