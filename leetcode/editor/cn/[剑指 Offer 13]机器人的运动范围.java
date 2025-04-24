//地上有一个m行n列的方格，从坐标 [0,0] 到坐标 [m-1,n-1] 。一个机器人从坐标 [0, 0] 的格子开始移动，它每次可以向左、右、上、下移动一
//格（不能移动到方格外），也不能进入行坐标和列坐标的数位之和大于k的格子。例如，当k为18时，机器人能够进入方格 [35, 37] ，因为3+5+3+7=18。但
//它不能进入方格 [35, 38]，因为3+5+3+8=19。请问该机器人能够到达多少个格子？ 
//
// 
//
// 示例 1： 
//
// 输入：m = 2, n = 3, k = 1
//输出：3
// 
//
// 示例 2： 
//
// 输入：m = 3, n = 1, k = 0
//输出：1
// 
//
// 提示： 
//
// 
// 1 <= n,m <= 100 
// 0 <= k <= 20 
// 
// Related Topics 深度优先搜索 广度优先搜索 动态规划 👍 442 👎 0


import java.util.LinkedList;
import java.util.Queue;

//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int movingCount(int m, int n, int k) {
        return solution2(m, n, k);
    }

    /**
     * 广度优先搜索+记忆
     * 时间复杂度 O(m*n)
     * 空间复杂度 O(m*n)
     * #思路
     * 1.每次向上或者向下移动，注意记录已经移动过的位置，作为动态规划转移的条件；
     */
    public int solution1(int m, int n, int k) {
        if (k == 0) {
            return 1;
        }
        // 记录坐标
        Queue<int[]> queue = new LinkedList<>();

        // 向右或者向下的数组
        int[] dx = {0, 1};
        int[] dy = {1, 0};

        // 记录已经访问过的位置
        boolean[][] visited = new boolean[m][n];

        queue.offer(new int[]{0, 0});
        visited[0][0] = true;
        int ans = 1;

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            int x = cell[0];
            int y = cell[1];

            // 向右或者向下
            for (int i = 0; i < 2; i++) {
                int tx = x + dx[i];
                int ty = y + dy[i];
                if (tx < 0 || tx >= m || ty < 0 || ty >= n || visited[tx][ty] || get(tx) + get(ty) > k) {
                    continue;
                }
                queue.offer(new int[]{tx, ty});
                visited[tx][ty] = true;
                ans++;
            }
        }
        return ans;
    }

    private int get(int x) {
        int res = 0;
        while (x != 0) {
            res += x % 10;
            x /= 10;
        }
        return res;
    }


    /**
     * 动态规划+递推
     * 时间复杂度 O(m)
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 1.递推主要根据相邻格子判断是否可达；
     */
    public int solution2(int m, int n, int k) {
        if (k == 0) {
            return 1;
        }
        boolean[][] visited = new boolean[m][n];
        visited[0][0] = true;
        int ans = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if ((i == 0 && j == 0) || get(i) + get(j) > k) {
                    continue;
                }
                // 注意这里的或运算，只要有一个可达
                if (i >= 1) {
                    visited[i][j] |= visited[i - 1][j];
                }
                if (j >= 1) {
                    visited[i][j] |= visited[i][j - 1];
                }
                ans += visited[i][j] ? 1 : 0;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
