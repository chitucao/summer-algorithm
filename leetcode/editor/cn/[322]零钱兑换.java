//给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。
//
// 计算并返回可以凑成总金额所需的 最少的硬币个数 。如果没有任何一种硬币组合能组成总金额，返回 -1 。
//
// 你可以认为每种硬币的数量是无限的。
//
//
//
// 示例 1：
//
//
//输入：coins = [1, 2, 5], amount = 11
//输出：3
//解释：11 = 5 + 5 + 1
//
// 示例 2：
//
//
//输入：coins = [2], amount = 3
//输出：-1
//
// 示例 3：
//
//
//输入：coins = [1], amount = 0
//输出：0
//
//
// 示例 4：
//
//
//输入：coins = [1], amount = 1
//输出：1
//
//
// 示例 5：
//
//
//输入：coins = [1], amount = 2
//输出：2
//
//
//
//
// 提示：
//
//
// 1 <= coins.length <= 12
// 1 <= coins[i] <= 2³¹ - 1
// 0 <= amount <= 10⁴
//
// Related Topics 广度优先搜索 数组 动态规划 👍 1613 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Arrays;

/**
 * 解法1：递归+记忆化搜索
 * 解法2：动态规划
 *
 * @rcategory 本属于背包问题
 */
class Solution {
    public int coinChange(int[] coins, int amount) {
        return solution0(coins, amount);
    }

    /**
     * 递归+记忆化搜索
     * 时间复杂度 O(Sn)  S表示兑换金额，n表示硬币种类
     * 空间复杂度 O(S)   记忆化数组
     * #思路
     * 转移方程：将问题拆解成兑换完其中一个硬币后的问题（可以是任意一个，所以需要遍历），然后得出最小值；
     * 单个硬币至少一元，所以最多有amount个硬币，建立这个缓存数组，（注意使用amount-1的下标，防止最大值越界）；
     */
    public int solution1(int[] coins, int amount) {
        int[] cache = new int[amount];
        return coinChange(coins, amount, cache);
    }

    private int coinChange(int[] coins, int remain, int[] cache) {
        if (remain < 0) {
            return -1;
        }
        if (remain == 0) {
            return 0;
        }

        // 直接从缓存获取
        if (cache[remain - 1] != 0) {
            return cache[remain - 1];
        }

        // 递归计算使用一个硬币后的情况
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int count = coinChange(coins, remain - coin, cache);
            if (count >= 0 && count + 1 < min) {    // 注意我这里用的是count+1比较，另外-1情况不考虑
                min = 1 + count;
            }
        }

        cache[remain - 1] = min == Integer.MAX_VALUE ? -1 : min;
        return cache[remain - 1];
    }

    /**
     * 动态规划
     * 时间复杂度 O(Sn)  S表示兑换金额，n表示硬币种类
     * 空间复杂度 O(S)   记忆化数组
     * #思路
     * 转移方程：f(i) = min(f(i-coins[...]))+1   当前硬币值只能由1个其它硬币值相加得来，所以取最小的那个就好了；
     * 注意计算时每次需要取最小数量，所以初始化是要设置一个最大的数量；
     */
    public int solution2(int[] coins, int amount) {
        int[] dp = new int[amount + 1]; // 这里主要是方便计算，索引即金额
        Arrays.fill(dp, amount + 1);    // 设置一个超过范围的数字，这一步很重要

        // 因为前面有fill默认值，所以这里第一个位置初始化为0，后面的要从这个数填充相加
        dp[0] = 0;

        // 注意这里是从1到amount，语义上来说就是amount金额，而不是索引
        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    // 遍历找到最小的那个
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }

    public int solution0(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (i >= coin) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        return dp[amount] == amount + 1 ? -1 : dp[amount];
    }
}
//leetcode submit region end(Prohibit modification and deletion)
