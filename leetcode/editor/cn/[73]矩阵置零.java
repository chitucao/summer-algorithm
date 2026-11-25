//给定一个 m x n 的矩阵，如果一个元素为 0 ，则将其所在行和列的所有元素都设为 0 。请使用 原地 算法。 
//
// 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
//输出：[[1,0,1],[0,0,0],[1,0,1]]
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
//输出：[[0,0,0,0],[0,4,5,0],[0,3,1,0]]
// 
//
// 
//
// 提示： 
//
// 
// m == matrix.length 
// n == matrix[0].length 
// 1 <= m, n <= 200 
// -2³¹ <= matrix[i][j] <= 2³¹ - 1 
// 
//
// 
//
// 进阶： 
//
// 
// 一个直观的解决方案是使用 O(mn) 的额外空间，但这并不是一个好的解决方案。 
// 一个简单的改进方案是使用 O(m + n) 的额外空间，但这仍然不是最好的解决方案。 
// 你能想出一个仅使用常量空间的解决方案吗？ 
// 
//
// Related Topics 数组 哈希表 矩阵 👍 823 👎 0

/**
 * 解法1：两个标记数组
 * 解法2：复用上边和左边数组+两个标记变量
 * 解法3：复用上边和左边数组+一个标记变量 PF
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public void setZeroes(int[][] matrix) {
        solution3(matrix);
    }

    /**
     * 两个标记数组
     * 时间复杂度 O(mn)  两次遍历
     * 空间复杂度 O(m+n)
     */
    public void solution1(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        boolean[] rows = new boolean[m];
        boolean[] cols = new boolean[n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    rows[i] = true;
                    cols[j] = true;
                }
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (rows[i] || cols[j]) {
                    matrix[i][j] = 0;
                }
            }
        }

    }

    /**
    * 复用上边和左边数组+两个标记变量
    * 时间复杂度 O(mn)
    * 空间复杂度 O(1)
    */
    public void solution2(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        boolean row0Flag = false;
        boolean col0Flag = false;

        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                col0Flag = true;
            }
        }

        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                row0Flag = true;
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = matrix[0][j] = 0;
                }
            }
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (col0Flag) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }

        if (row0Flag) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }

    }

    /**
    * 复用上边和左边数组+1个标记变量
    * 时间复杂度 O(mn)
    * 空间复杂度 O(1)
    */
    public void solution3(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        // 这里需要单独维护一个col0Flag是因为，matrix[0][0] == 0 不能区分是行包含0还是列包含0
        boolean col0Flag = false;

        for (int i = 0; i < m; i++) {

            // 注意这个要提前，如果先走下面的，会导致判断的值之前呗下面改过了
            if (matrix[i][0] == 0) {
                col0Flag = true;
            }

            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = matrix[0][j] = 0;
                }
            }

        }

        // 注意这里要遍历到==0
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 1; j < n; j++) {
                // 所以最终第一行是通过这里判断的 也就是matrix[0][0]
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
            // 遍历完了，还没有处理第一列，第一列是通过col0Flag判断的
            if (col0Flag) {
                matrix[i][0] = 0;
            }
        }

    }
}
//leetcode submit region end(Prohibit modification and deletion)
