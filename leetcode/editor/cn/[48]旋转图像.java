//给定一个 n × n 的二维矩阵 matrix 表示一个图像。请你将图像顺时针旋转 90 度。
//
// 你必须在 原地 旋转图像，这意味着你需要直接修改输入的二维矩阵。请不要 使用另一个矩阵来旋转图像。
//
//
//
// 示例 1：
//
//
//输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[[7,4,1],[8,5,2],[9,6,3]]
//
//
// 示例 2：
//
//
//输入：matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
//输出：[[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
//
//
//
//
// 提示：
//
//
// n == matrix.length == matrix[i].length
// 1 <= n <= 20
// -1000 <= matrix[i][j] <= 1000
//
//
//
// Related Topics 数组 数学 矩阵 👍 1215 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.TreeMap;

/**
 * 解法1：使用辅助数组
 * 解法2：原地旋转
 * 解法3：两次翻转
 */
class Solution {
    public void rotate(int[][] matrix) {
        solution0(matrix);
    }

    /**
     * 辅助数组
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n^2)
     * #思路
     * 对于矩阵中第 i 行的第 j 个元素，在旋转后，它出现在倒数第 i 列的第 j 个位置。
     * matrix[row][column] 将会被移动到 matrix[column][n-row-1]
     * <p>
     * 注意倒过来后是从n-1-i下标开始
     */
    public void solution1(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        int n = matrix.length;

        // tempMatrix[column][n-row-1]
        int[][] tempMatrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                tempMatrix[j][n - i - 1] = matrix[i][j];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = tempMatrix[i][j];
            }
        }
    }

    /**
     * 原地旋转
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * #思路
     * 定义一个临时数组记录上面元素的位置，然后从上面开始替换元素
     * 上 > 左
     * 左 > 下
     * 下 > 右
     * 右 > 上
     * 注意有的位置不需要参与旋转，只需要一半，行0 ~ n/2，列0 ~ (n+1)/2； 偶数n/2，奇数(n+1)/2
     * 这里可以把最后一步写了，从后向前推导
     */
    public void solution2(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {               // 注意边界
            for (int j = 0; j < (n + 1) / 2; j++) {     // 注意边界
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }
    }

    /**
     * 翻转代替旋转
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     * #思路
     * 1.先水平翻转，然后左下对角线翻转；
     * 水平 行n/2 matrix[row][column] = matrix[n-row-1][column]；栈
     * 对角线 matrix[row][column] = matrix[column][row]；
     */
    public void solution3(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }
        int n = matrix.length;

        // 水平翻转
        for (int i = 0; i < n / 2; i++) {   // 这里是水平翻转一半
            for (int j = 0; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - i - 1][j];
                matrix[n - i - 1][j] = temp;
            }
        }

        // 对角线翻转
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {   // 注意这里对角线的处理，是<,不是小于等于
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    public void solution0(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return;
        }

        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < (n + 1) / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - j - 1][i];
                matrix[n - j - 1][i] = matrix[n - i - 1][n - j - 1];
                matrix[n - i - 1][n - j - 1] = matrix[j][n - i - 1];
                matrix[j][n - i - 1] = temp;
            }
        }

        return;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
