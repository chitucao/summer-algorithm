//一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。
//
// 机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish” ）。
//
// 问总共有多少条不同的路径？
//
//
//
// 示例 1：
//
//
//输入：m = 3, n = 7
//输出：28
//
// 示例 2：
//
//
//输入：m = 3, n = 2
//输出：3
//解释：
//从左上角开始，总共有 3 条路径可以到达右下角。
//1. 向右 -> 向下 -> 向下
//2. 向下 -> 向下 -> 向右
//3. 向下 -> 向右 -> 向下
//
//
// 示例 3：
//
//
//输入：m = 7, n = 3
//输出：28
//
//
// 示例 4：
//
//
//输入：m = 3, n = 3
//输出：6
//
//
//
// 提示：
//
//
// 1 <= m, n <= 100
// 题目数据保证答案小于等于 2 * 10⁹
//
// Related Topics 数学 动态规划 组合数学 👍 1268 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：动态规划 PF
 * 解法2：公式  组合数学  //REMB
 */
class Solution {
    public int uniquePaths(int m, int n) {
        return solution0(m, n);
    }

    /**
     * 动态规划
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 转移方程： 只能从上边m-1或者左边n-1过来，并且n=0或者m=0的时候，对应的过来路径数量为1（只有当前一条路径）；
     * dp[m][n] = dp[m][n-1] + dp[m-1][n]
     */
    public int solution1(int m, int n) {
        int[][] dp = new int[m][n];

        // 行初始化
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }

        // 列初始化
        for (int i = 0; i < n; i++) {
            dp[0][i] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }

    /**
     * 公式 组合数学
     * 时间复杂度 O(m)
     * 空间复杂度 O(1)
     */
    public int solution2(int m, int n) {
        long ans = 1;   // 注意用long类型避免溢出，后面再用int类型
        // 这个循环一共执行m-1次，i从1~m-1，j从n~n+m-2
        for (int i = 1, j = n; i < m; i++, j++) {
            ans = ans * j / i;  // 这里不用用 *=，很奇怪
        }
        return (int) ans;
    }

    public int solution0(int m, int n) {
        long ans = 1;
        for (int i = 1, j = n; i < m; i++, j++) {
            ans = ans * j / i;
        }
        return (int) ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
