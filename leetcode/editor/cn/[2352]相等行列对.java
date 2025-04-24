//给你一个下标从 0 开始、大小为 n x n 的整数矩阵 grid ，返回满足 Ri 行和 Cj 列相等的行列对 (Ri, Cj) 的数目。
//
// 如果行和列以相同的顺序包含相同的元素（即相等的数组），则认为二者是相等的。
//
//
//
// 示例 1：
//
//
//
//
//输入：grid = [[3,2,1],[1,7,6],[2,7,7]]
//输出：1
//解释：存在一对相等行列对：
//- (第 2 行，第 1 列)：[2,7,7]
//
//
// 示例 2：
//
//
//
//
//输入：grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]
//输出：3
//解释：存在三对相等行列对：
//- (第 0 行，第 0 列)：[3,1,2,2]
//- (第 2 行, 第 2 列)：[2,4,2,2]
//- (第 3 行, 第 2 列)：[2,4,2,2]
//
//
//
//
// 提示：
//
//
// n == grid.length == grid[i].length
// 1 <= n <= 200
// 1 <= grid[i][j] <= 10⁵
//
//
// Related Topics 数组 哈希表 矩阵 模拟 👍 62 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 解法1：双重遍历+依次比较
 * 解法2：哈希表
 */
class Solution {
    public int equalPairs(int[][] grid) {
        return solution2(grid);
    }

    /**
     * 双重遍历+依次比较
     * 时间复杂度 O(n^3)
     * 空间复杂度 O(1)
     */
    public int solution1(int[][] grid) {
        int n = grid.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (check(i, j, grid, n)) {
                    ans++;
                }
            }
        }
        return ans;
    }

    private boolean check(int i, int j, int[][] grid, int n) {
        for (int k = 0; k < n; k++) {
            if (grid[i][k] != grid[k][j]) {
                return false;
            }
        }
        return true;
    }

    /**
     * 哈希表
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n^2)
     * #思路
     * 组装行数组一起记录到哈希表中，然后遍历列数组累加
     */
    public int solution2(int[][] grid) {
        int n = grid.length;
        Map<List<Integer>, Integer> map = new HashMap<>();
        for (int[] row : grid) {
            List<Integer> level = new ArrayList<>();
            for (int i : row) {
                level.add(i);
            }
            map.put(level, map.getOrDefault(level, 0) + 1);
        }

        int ans = 0;
        for (int j = 0; j < n; j++) {
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                level.add(grid[i][j]);
            }
            if (map.containsKey(level)) {
                ans += map.get(level);
            }
        }

        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
