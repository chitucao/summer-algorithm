//给你一个整数数组 prices 和一个整数 k ，其中 prices[i] 是某支给定的股票在第 i 天的价格。 
//
// 设计一个算法来计算你所能获取的最大利润。你最多可以完成 k 笔交易。也就是说，你最多可以买 k 次，卖 k 次。 
//
// 注意：你不能同时参与多笔交易（你必须在再次购买前出售掉之前的股票）。 
//
// 
//
// 示例 1： 
//
// 
//输入：k = 2, prices = [2,4,1]
//输出：2
//解释：在第 1 天 (股票价格 = 2) 的时候买入，在第 2 天 (股票价格 = 4) 的时候卖出，这笔交易所能获得利润 = 4-2 = 2 。 
//
// 示例 2： 
//
// 
//输入：k = 2, prices = [3,2,6,5,0,3]
//输出：7
//解释：在第 2 天 (股票价格 = 2) 的时候买入，在第 3 天 (股票价格 = 6) 的时候卖出, 这笔交易所能获得利润 = 6-2 = 4 。
//     随后，在第 5 天 (股票价格 = 0) 的时候买入，在第 6 天 (股票价格 = 3) 的时候卖出, 这笔交易所能获得利润 = 3-0 = 3 
//。 
//
// 
//
// 提示： 
//
// 
// 1 <= k <= 100 
// 1 <= prices.length <= 1000 
// 0 <= prices[i] <= 1000 
// 
//
// Related Topics 数组 动态规划 👍 1382 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：DP 二维
 * 解法2：DP 压缩
 */
class Solution {
    public int maxProfit(int k, int[] prices) {
        return solution2(k, prices);
    }

    /**
     * DP
     * 时间复杂度 O(nk)
     * 空间复杂度 O(nk)
     * # 思路
     * 1.一笔交易 leetcode 121
     *     buy1 = max(buy1, -p)             // 不动，或者今天买入：钱包 = 0 - p
     *     sell1 = max(sell1,buy1+p)        // 不动，或者今天卖出：钱包 = buy1 + p
     * 2.两笔交易 leetcode 123
     *     buy2 = max(buy2, sell1 -p)       // 带着第一笔的利润，今天买入
     *     sell2 = max(sell2,buy2+p)
     * 状态定义 i表示天数，j表示交易次数（卖出才算）
     *  buy[i][j]：到第 i 天为止，恰好完成了 j 笔交易，手里持有一支股票时的最大利润。
     *  sell[i][j]：到第 i 天为止，恰好完成了 j 笔交易，手里不持有股票时的最大利润。
     * 转移方程
     *  buy[i][j]  = max(buy[i-1][j],  sell[i-1][j]   - prices[i])   // 买入不改变交易数
     *  sell[i][j] = max(sell[i-1][j], buy[i-1][j-1] + prices[i])    // 卖出，交易数 +1
     */
    public int solution1(int k, int[] prices) {
        int n = prices.length;
        k = Math.min(n / 2, k); // 最多能够执行n/2次交易
        int[][] buy = new int[n][k + 1];
        int[][] sell = new int[n][k + 1];

        buy[0][0] = -prices[0]; // 第 0 天买入，还没完成任何交易     (这个表示买的状态，不买的状态是sell[0][0])
        sell[0][0] = 0; // 第 0 天什么都不做

        /**
        * 第 0 天每个状态应该是多少
        * 状态	含义	是否可能	值
        * sell[0][0]	没交易过，空手	可能	0
        * buy[0][0]	第 0 天买入，还没卖	可能	−prices[0]
        * sell[0][j]，j ≥ 1	第 0 天已经卖完 j 笔	不可能	负无穷
        * buy[0][j]，j ≥ 1	第 0 天已卖完 j 笔，又持有一支	不可能	负无穷
        * 只有一天，最多买一次，不可能已经完成过交易。前两行在循环上面单独赋值了，循环处理的是后两行，所以 j 从 1 开始。
        *
        * 如果留着默认的 0，会算错
        * buy[0][1] = 0 的意思是：完成了 1 笔交易，还白拿了一支股票，一分钱没花。后面卖掉它，就凭空多出一笔利润。
        *
        * 例子：k = 2，prices = [3, 5, 4, 4]，正确答案是 2（3 元买，5 元卖）。
        *
        *
        * sell[1][2] = max(sell[0][2], buy[0][1] + 5)
        *            = max(0, 0 + 5)
        *            = 5          ← 把「白拿的股票」卖了 5 元
        * 最后返回 5，错了。设成负无穷后，buy[0][1] + 5 还是一个极小的数，max 不会选它，这个不可能的状态也就不会被用上。
        */
        for (int j = 1; j <= k; j++) {
            buy[0][j] = sell[0][j] = Integer.MIN_VALUE / 2;
        }

        for (int i = 1; i < n; i++) {
            buy[i][0] = Math.max(buy[i - 1][0], sell[i - 1][0] - prices[i]);
            //                   ↑ 之前就买了，今天不动    ↑ 之前空手，今天买入   其实等价于 buy[i][0] = Math.max(buy[i - 1][0], -prices[i]);
            for (int j = 1; j <= k; j++) {
                buy[i][j] = Math.max(buy[i - 1][j], sell[i - 1][j] - prices[i]);
                sell[i][j] = Math.max(sell[i - 1][j], buy[i - 1][j - 1] + prices[i]);
            }
        }

        return Arrays.stream(sell[n - 1]).max().getAsInt(); // 求所有交易次数中的最大值
    }

    /**
     * DP压缩
     * 时间复杂度 O(nk)
     * 空间复杂度 O(k)
     *
     * # 思路
     * 第 i 天的状态只依赖第 i-1 天，所以去掉天数这一维，只保留交易次数 j
     *  buy[j]：到当前这一天为止，恰好完成 j 笔交易，手里持有一支股票时的最大利润
     *  sell[j]：到当前这一天为止，恰好完成 j 笔交易，手里不持有股票时的最大利润
     * 每天开始时，数组里存的是前一天的值，更新后就变成今天的值
     *
     * # j 为什么可以正序遍历（和 718 必须倒序不同）
     *  sell[j] 用到的 buy[j-1] 可能是今天刚更新过的，相当于「今天买入、今天卖出」，利润为 0，
     *  不会多算钱，所以结果不受影响
     */
    public int solution2(int k, int[] prices) {
        int n = prices.length;
        k = Math.min(k, n / 2); // 最多只能完成 n/2 笔交易，先缩小 k，再按 k 开数组
        int[] buy = new int[k + 1];
        int[] sell = new int[k + 1]; // sell[0] = 0：从没交易过，空手，之后一直保持 0

        // 第 0 天：唯一可能持有股票的方式是今天买入，还没完成任何交易
        buy[0] = -prices[0];
        // 第 0 天不可能已经完成 j (j >= 1) 笔交易，标为不可达
        // 不能留默认的 0，否则 buy[j] = 0 相当于白拿一支股票；除以 2 是防止后面减价格时溢出
        for (int j = 1; j <= k; j++) {
            buy[j] = sell[j] = Integer.MIN_VALUE / 2;
        }

        for (int i = 1; i < n; i++) {
            // 还没完成任何交易时持有股票：之前就买了，或者今天从空手买入
            // sell[0] 恒为 0，等价于 max(buy[0], -prices[i])，即负的历史最低价（121 的思路）
            buy[0] = Math.max(buy[0], sell[0] - prices[i]);
            for (int j = 1; j <= k; j++) {
                // 持有：今天不动，或者在完成 j 笔之后今天买入（买入不改变交易数）
                buy[j] = Math.max(buy[j], sell[j] - prices[i]);
                // 空手：今天不动，或者把完成 j-1 笔后买入的那支今天卖掉（卖出才算完成一笔，交易数 +1）
                sell[j] = Math.max(sell[j], buy[j - 1] + prices[i]);
            }
        }
        // 状态是「恰好 j 笔」，最优解不一定用满 k 笔（比如一路下跌时一笔不做最好），所以取所有 j 的最大值
        return Arrays.stream(sell).max().getAsInt();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
