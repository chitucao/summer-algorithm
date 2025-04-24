//给你一个正整数 n ，生成一个包含 1 到 n² 所有元素，且元素按顺时针顺序螺旋排列的 n x n 正方形矩阵 matrix 。
//
//
//
// 示例 1：
//
//
//输入：n = 3
//输出：[[1,2,3],[8,9,4],[7,6,5]]
//
//
// 示例 2：
//
//
//输入：n = 1
//输出：[[1]]
//
//
//
//
// 提示：
//
//
// 1 <= n <= 20
//
//
// Related Topics 数组 矩阵 模拟 👍 913 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：转向模拟
 * 解法2：按层模拟
 */
class Solution {
    public int[][] generateMatrix(int n) {
        return solution0(n);
    }

    /**
     * 转向模拟
     * 时间复杂度 O(mn)
     * 空间复杂度 O(1)
     * <p>
     * #这里的转向判断有点多，可能会影响一点性能
     */
    public int[][] solution1(int n) {
        int[][] matrix = new int[n][n];
        int[][] dirs = new int[][]{{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int dirIdx = 0;
        int max = n * n;    // 最大值
        int num = 1;
        int i = 0;
        int j = 0;
        while (num <= max) {
            matrix[i][j] = num++;

            // 判断新的位置是否满足要求，如果满足，需要转向，即调整dirIdx
            int newi = i + dirs[dirIdx][0];
            int newj = j + dirs[dirIdx][1];
            if (newi < 0 || newi >= n || newj < 0 || newj >= n || matrix[newi][newj] != 0) {
                dirIdx = (dirIdx + 1) % 4;
            }
            i += dirs[dirIdx][0];
            j += dirs[dirIdx][1];
        }

        return matrix;
    }

    /**
     * 按层模拟
     * 时间复杂度 O(mn)
     * 空间复杂度 O(1)
     */
    public int[][] solution2(int n) {
        int[][] matrix = new int[n][n];

        int l = 0;
        int r = n - 1;
        int t = 0;
        int d = n - 1;

        // 初始值
        int num = 1;

        // 注意这里的终止条件
        while (l <= r && t <= d) {
            for (int col = l; col <= r; col++) {
                matrix[t][col] = num++;
            }

            for (int row = t + 1; row <= d; row++) {
                matrix[row][r] = num++;
            }

            if (l < r && t < d) {
                for (int col = r - 1; col > l; col--) {
                    matrix[d][col] = num++;
                }
                for (int row = d; row > t; row--) {
                    matrix[row][l] = num++;
                }
            }

            l++;
            r--;
            t++;
            d--;
        }

        return matrix;
    }

    public int[][] solution0(int n) {
        int[][] matrix = new int[n][n];
        int t = 0;
        int d = n - 1;
        int l = 0;
        int r = n - 1;

        int num = 1;

        while (l <= r && t <= d) {
            for (int i = l; i <= r; i++) {
                matrix[t][i] = num++;
            }
            for (int i = t + 1; i <= d; i++) {
                matrix[i][r] = num++;
            }

            if (l < r && t < d) {
                for (int i = r - 1; i > l; i--) {
                    matrix[d][i] = num++;
                }
                for (int i = d; i > t; i--) {
                    matrix[i][l] = num++;
                }
            }
            l++;
            r--;
            t++;
            d--;
        }

        return matrix;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
