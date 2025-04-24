//给定一个 m x n 整数矩阵 matrix ，找出其中 最长递增路径 的长度。
//
// 对于每个单元格，你可以往上，下，左，右四个方向移动。 你 不能 在 对角线 方向上移动或移动到 边界外（即不允许环绕）。
//
//
//
// 示例 1：
//
//
//输入：matrix = [[9,9,4],[6,6,8],[2,1,1]]
//输出：4
//解释：最长递增路径为 [1, 2, 6, 9]。
//
// 示例 2：
//
//
//输入：matrix = [[3,4,5],[3,2,6],[2,2,1]]
//输出：4
//解释：最长递增路径是 [3, 4, 5, 6]。注意不允许在对角线方向上移动。
//
//
// 示例 3：
//
//
//输入：matrix = [[1]]
//输出：1
//
//
//
//
// 提示：
//
//
// m == matrix.length
// n == matrix[i].length
// 1 <= m, n <= 200
// 0 <= matrix[i][j] <= 2³¹ - 1
//
// Related Topics 深度优先搜索 广度优先搜索 图 拓扑排序 记忆化搜索 动态规划 👍 616 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：dfs+记忆化
 * 解法2：拓扑排序 //undo
 */
class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        return solution0(matrix);
    }

    /**
     * dfs+记忆化
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 遍历所有行列，进行深度优先搜索，每找到一个相邻的增大的元素，更新现有的值 = 新的位置的长度+1；
     * 使用记忆化，注意有多条路径，所以当前值为多条路径中最大的那个，和当前值做比较就好了；
     */
    private int rows;
    private int columns;
    private int[][] cache;
    private int[][] directions = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int solution1(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }

        rows = matrix.length;
        columns = matrix[0].length;
        cache = new int[rows][columns]; // 这里是使用记忆化搜索

        // 这里是更新ans的最大值
        int ans = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                ans = Math.max(ans, dfs(matrix, row, column));
            }
        }
        return ans;
    }

    private int dfs(int[][] matrix, int row, int column) {
        if (cache[row][column] != 0) {
            return cache[row][column];
        }

        // 第一次进来，至少一个元素，长度+1
        ++cache[row][column];

        for (int[] direction : directions) {
            int newRow = row + direction[0];
            int newColumn = column + direction[1];

            // 递增则继续执行dfs
            if (newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns
                    && matrix[newRow][newColumn] > matrix[row][column]) {
                cache[row][column] = Math.max(cache[row][column], dfs(matrix, newRow, newColumn) + 1);
            }
        }
        return cache[row][column];
    }


    /**
     * 拓扑排序 //undo
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     */
    public int solution2(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        rows = matrix.length;
        columns = matrix[0].length;
        int[][] outdegrees = new int[rows][columns];
        for (int i = 0; i < rows; ++i) {
            for (int j = 0; j < columns; ++j) {
                for (int[] dir : dirs) {
                    int newRow = i + dir[0], newColumn = j + dir[1];
                    if (newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns && matrix[newRow][newColumn] > matrix[i][j]) {
                        ++outdegrees[i][j];
                    }
                }
            }
        }
        Queue<int[]> queue = new LinkedList<int[]>();
        for (int i = 0; i < rows; ++i) {
            for (int j = 0; j < columns; ++j) {
                if (outdegrees[i][j] == 0) {
                    queue.offer(new int[]{i, j});
                }
            }
        }
        int ans = 0;
        while (!queue.isEmpty()) {
            ++ans;
            int size = queue.size();
            for (int i = 0; i < size; ++i) {
                int[] cell = queue.poll();
                int row = cell[0], column = cell[1];
                for (int[] dir : dirs) {
                    int newRow = row + dir[0], newColumn = column + dir[1];
                    if (newRow >= 0 && newRow < rows && newColumn >= 0 && newColumn < columns && matrix[newRow][newColumn] < matrix[row][column]) {
                        --outdegrees[newRow][newColumn];
                        if (outdegrees[newRow][newColumn] == 0) {
                            queue.offer(new int[]{newRow, newColumn});
                        }
                    }
                }
            }
        }
        return ans;
    }

    int m;
    int n;
    int[][] dirs = new int[][]{{0, 1}, {0, -1}, {-1, 0}, {1, 0}};


    public int solution0(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        m = matrix.length;
        n = matrix[0].length;
        cache = new int[m][n];

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans = Math.max(ans, dfs0(matrix, i, j));
            }
        }
        return ans;

    }

    private int dfs0(int[][] matrix, int i, int j) {
        if (cache[i][j] != 0) {
            return cache[i][j];
        }

        cache[i][j]++;

        for (int[] dir : directions) {
            int newi = dir[0] + i;
            int newj = dir[1] + j;
            if (newi >= 0 && newi < m && newj >= 0 && newj < n && matrix[newi][newj] > matrix[i][j]) {
                cache[i][j] = Math.max(cache[i][j], dfs0(matrix, newi, newj) + 1);
            }
        }
        return cache[i][j];
    }
}
//leetcode submit region end(Prohibit modification and deletion)
