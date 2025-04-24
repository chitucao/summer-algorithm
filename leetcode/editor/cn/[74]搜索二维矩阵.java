//编写一个高效的算法来判断 m x n 矩阵中，是否存在一个目标值。该矩阵具有如下特性： 
//
// 
// 每行中的整数从左到右按升序排列。 
// 每行的第一个整数大于前一行的最后一个整数。 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
//输出：true
// 
//
// 示例 2： 
// 
// 
//输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
//输出：false
// 
//
// 
//
// 提示： 
//
// 
// m == matrix.length 
// n == matrix[i].length 
// 1 <= m, n <= 100 
// -10⁴ <= matrix[i][j], target <= 10⁴ 
// 
//
// Related Topics 数组 二分查找 矩阵 👍 740 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：两次二分查找
 * 解法2：一次二分查找
 */
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        return solution1(matrix, target);
    }

    /**
     * 两次二分查找
     * 时间复杂度 O(logmn)
     * 空间复杂度 O(1)
     */
    public boolean solution1(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int row = searchRow(matrix, target);
        if (row == -1) {
            return false;
        }
        return searchCol(matrix[row], target);
    }

    private int searchRow(int[][] matrix, int target) {
        int l = -1;
        int r = matrix.length - 1;
        while (l < r) { // 注意这里是l < r
            int mid = l + (r - l + 1) / 2;  // 注意这里是(r-l+1)/2
            if (matrix[mid][0] <= target) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean searchCol(int[] columns, int target) {
        int l = 0;
        int r = columns.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (columns[mid] < target) {
                l = mid + 1;
            } else if (columns[mid] > target) {
                r = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    /**
     * 一次二分查找
     * 时间复杂度 O(logmn)
     * 空间复杂度 O(1)
     */
    public boolean solution2(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int m = matrix.length;
        int n = matrix[0].length;

        int l = 0;
        int r = m * n - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int num = matrix[mid / n][mid % n];
            if (num < target) {
                l = mid + 1;
            } else if (num > target) {
                r = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
