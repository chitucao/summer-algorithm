//给你一个整数数组 cost ，其中 cost[i] 是从楼梯第 i 个台阶向上爬需要支付的费用。一旦你支付此费用，即可选择向上爬一个或者两个台阶。
//
// 你可以选择从下标为 0 或下标为 1 的台阶开始爬楼梯。
//
// 请你计算并返回达到楼梯顶部的最低花费。
//
//
//
// 示例 1：
//
//
//输入：cost = [10,15,20]
//输出：15
//解释：你将从下标为 1 的台阶开始。
//- 支付 15 ，向上爬两个台阶，到达楼梯顶部。
//总花费为 15 。
//
//
// 示例 2：
//
//
//输入：cost = [1,100,1,1,1,100,1,1,100,1]
//输出：6
//解释：你将从下标为 0 的台阶开始。
//- 支付 1 ，向上爬两个台阶，到达下标为 2 的台阶。
//- 支付 1 ，向上爬两个台阶，到达下标为 4 的台阶。
//- 支付 1 ，向上爬两个台阶，到达下标为 6 的台阶。
//- 支付 1 ，向上爬一个台阶，到达下标为 7 的台阶。
//- 支付 1 ，向上爬两个台阶，到达下标为 9 的台阶。
//- 支付 1 ，向上爬一个台阶，到达楼梯顶部。
//总花费为 6 。
//
//
//
//
// 提示：
//
//
// 2 <= cost.length <= 1000
// 0 <= cost[i] <= 999
//
// Related Topics 数组 动态规划 👍 842 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划
 * 解法2：滚动数组
 */
class Solution {
    public int minCostClimbingStairs(int[] cost) {
        return solution0(cost);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 当前这一步只能从i-1和i-2位置过来，选择最小的那个成本就好了;
     * 初始化的时候，dp[0] = dp[1] = 0，第一步可以选择一步或者两步，之前那一步不需要成本；
     */
    public int solution1(int[] cost) {
        // 因为楼顶在所有花费的最后，所以这里是n+1
        int[] dp = new int[cost.length + 1];
        dp[0] = dp[1] = 0;  // 到达0和到达1的之前花费都是0
        for (int i = 2; i <= cost.length; i++) {
            dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }
        return dp[cost.length];
    }

    /**
     * 滚动数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * 2~n 返回cur
     */
    public int solution2(int[] cost) {
        int pre = 0;
        int cur = 0;
        int next;
        for (int i = 2; i <= cost.length; i++) {    // 注意这里是<=
            next = Math.min(pre + cost[i - 2], cur + cost[i - 1]);
            pre = cur;
            cur = next;
        }
        return cur;
    }

    public int solution0(int[] cost) {
        int n = cost.length;
        int pre = 0;
        int cur = 0;
        int next;
        for (int i = 2; i <= n; i++) {
            next = Math.min(pre + cost[i - 2], cur + cost[i - 1]);
            pre = cur;
            cur = next;
        }
        return cur;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
