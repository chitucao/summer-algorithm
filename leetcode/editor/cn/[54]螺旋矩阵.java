//给你一个 m 行 n 列的矩阵 matrix ，请按照 顺时针螺旋顺序 ，返回矩阵中的所有元素。
//
//
//
// 示例 1：
//
//
//输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[1,2,3,6,9,8,7,4,5]
//
//
// 示例 2：
//
//
//输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
//输出：[1,2,3,4,8,12,11,10,9,5,6,7]
//
//
//
//
// 提示：
//
//
// m == matrix.length
// n == matrix[i].length
// 1 <= m, n <= 10
// -100 <= matrix[i][j] <= 100
//
// Related Topics 数组 矩阵 模拟 👍 986 👎 0

import java.util.List;
import java.util.ArrayList;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：转向模拟
 * 解法2：按层模拟
 */
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        return solution0(matrix);
    }

    /**
     * 转向模拟
     * 时间复杂度 O(m*n)
     * 空间复杂度 O(m*n)
     * <p>
     * #思路
     * 1.记录总的次数遍历；
     * 2.设置一个visisted记录已经访问过的；
     * 3.定义一个directions记录转向，通过row，column的数值或者visited的数值来转向；
     */
    public List<Integer> solution1(int[][] matrix) {
        List<Integer> res = new ArrayList<Integer>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return res;
        }

        int rows = matrix.length;
        int columns = matrix[0].length;
        int total = rows * columns;

        boolean[][] visited = new boolean[rows][columns];  // 标记访问过的坐标
        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};  // 方向，这里对应右、下、左、上

        // 当前位置xy
        int row = 0;
        int column = 0;
        int directIndex = 0;

        for (int i = 0; i < total; i++) {

            res.add(matrix[row][column]);
            visited[row][column] = true;

            // 判断是否需要跳转方向
            int nextRow = row + directions[directIndex][0];
            int nextColumn = column + directions[directIndex][1];
            if (nextRow < 0 || nextRow >= rows || nextColumn < 0 || nextColumn >= columns || visited[nextRow][nextColumn]) {
                directIndex = (directIndex + 1) % 4;
            }

            row += directions[directIndex][0];
            column += directions[directIndex][1];
        }

        return res;
    }


    /**
     * 按层模拟
     * 时间复杂度 O(m*n)
     * 空间复杂度 O(1)
     * #思路
     * 定义四个边界元素，left，right，top，buttom，按层向里面逼近；
     */
    public List<Integer> solution2(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return res;
        }
        int rows = matrix.length;
        int columns = matrix[0].length;

        // 四条边  应该用l,r,u,d      左右上下 left right up down
        int left = 0;
        int right = columns - 1;
        int top = 0;
        int bottom = rows - 1;

        while (left <= right && top <= bottom) {
            for (int column = left; column <= right; column++) {
                res.add(matrix[top][column]);
            }
            for (int row = top + 1; row <= bottom; row++) {
                res.add(matrix[row][right]);
            }
            if (left < right && top < bottom) { // 注意加上这里的判断，可能4步中走2步就走完了
                for (int column = right - 1; column > left; column--) {
                    res.add(matrix[bottom][column]);
                }
                for (int row = bottom; row > top; row--) {
                    res.add(matrix[row][left]);
                }
            }
            left++;
            right--;
            top++;
            bottom--;
        }
        return res;
    }

    public List<Integer> solution0(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return res;
        }
        int m = matrix.length;
        int n = matrix[0].length;

        int l = 0;
        int r = n - 1;
        int u = 0;
        int d = m - 1;
        while (l <= r && u <= d) {
            for (int i = l; i <= r; i++) {
                res.add(matrix[u][i]);
            }
            for (int i = u + 1; i <= d; i++) {
                res.add(matrix[i][r]);
            }

            if (l < r && u < d) {
                for (int i = r - 1; i > l; i--) {
                    res.add(matrix[d][i]);
                }

                for (int i = d; i >= u + 1; i--) {
                    res.add(matrix[i][l]);
                }
            }
            l++;
            r--;
            u++;
            d--;
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
