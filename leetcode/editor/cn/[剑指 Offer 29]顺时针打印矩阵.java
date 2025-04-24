//输入一个矩阵，按照从外向里以顺时针的顺序依次打印出每一个数字。 
//
// 
//
// 示例 1： 
//
// 输入：matrix = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[1,2,3,6,9,8,7,4,5]
// 
//
// 示例 2： 
//
// 输入：matrix = [[1,2,3,4],[5,6,7,8],[9,10,11,12]]
//输出：[1,2,3,4,8,12,11,10,9,5,6,7]
// 
//
// 
//
// 限制： 
//
// 
// 0 <= matrix.length <= 100 
// 0 <= matrix[i].length <= 100 
// 
//
// 注意：本题与主站 54 题相同：https://leetcode-cn.com/problems/spiral-matrix/ 
// Related Topics 数组 矩阵 模拟 👍 362 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：转向模拟
 * 解法2：按层模拟
 */
class Solution {
    public int[] spiralOrder(int[][] matrix) {
        return solution2(matrix);
    }

    /**
     * 转向模拟
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     */
    public int[] solution1(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[0];
        }
        int rows = matrix.length;
        int columns = matrix[0].length;

        int[] res = new int[rows * columns];
        boolean[][] visited = new boolean[rows][columns];

        int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
        int direction = 0;

        int row = 0;
        int column = 0;

        for (int i = 0; i < rows * columns; i++) {
            res[i] = matrix[row][column];
            visited[row][column] = true;

            int newRow = row + directions[direction][0];
            int newColumn = column + directions[direction][1];

            if (newRow < 0 || newRow >= rows || newColumn < 0 || newColumn >= columns || visited[newRow][newColumn]) {
                direction = (direction + 1) % 4;
            }
            row += directions[direction][0];
            column += directions[direction][1];
        }

        return res;
    }

    /**
     * 按层模拟
     * 时间复杂度 O(mn)
     * 空间复杂度 O(1)
     */
    public int[] solution2(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[0];
        }
        int rows = matrix.length;
        int columns = matrix[0].length;

        int[] res = new int[rows * columns];

        int left = 0;
        int right = columns - 1;
        int top = 0;
        int buttom = rows - 1;

        int idx = 0;
        while (left <= right && top <= buttom) {
            for (int column = left; column <= right; column++) {
                res[idx++] = matrix[top][column];
            }
            for (int row = top + 1; row <= buttom; row++) {
                res[idx++] = matrix[row][right];
            }
            // 这里需要重新判断是因为上面改变了大小
            if (left < right && top < buttom) {
                for (int column = right - 1; column > left; column--) {
                    res[idx++] = matrix[buttom][column];
                }

                for (int row = buttom; row > top; row--) {
                    res[idx++] = matrix[row][left];
                }
            }
            top++;
            right--;
            buttom--;
            left++;
        }
        return res;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
