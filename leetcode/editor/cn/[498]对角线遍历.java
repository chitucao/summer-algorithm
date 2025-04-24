//给你一个大小为 m x n 的矩阵 mat ，请以对角线遍历的顺序，用一个数组返回这个矩阵中的所有元素。 
//
// 
//
// 示例 1： 
// 
// 
//输入：mat = [[1,2,3],[4,5,6],[7,8,9]]
//输出：[1,2,4,7,5,3,6,8,9]
// 
//
// 示例 2： 
//
// 
//输入：mat = [[1,2],[3,4]]
//输出：[1,2,3,4]
// 
//
// 
//
// 提示： 
//
// 
// m == mat.length 
// n == mat[i].length 
// 1 <= m, n <= 10⁴ 
// 1 <= m * n <= 10⁴ 
// -10⁵ <= mat[i][j] <= 10⁵ 
// 
//
// Related Topics 数组 矩阵 模拟 👍 389 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：模拟
 */
class Solution {
    public int[] findDiagonalOrder(int[][] mat) {
        return solution0(mat);
    }

    /**
     * 模拟
     * 时间复杂度 O(mn)  遍历所有的元素
     * 空间复杂度 O(1)
     * #思路
     * 偶数向右上，奇数向左下，一共m+n-1条对角线
     */
    public int[] solution1(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int pos = 0;

        int[] res = new int[m * n];

        // 遍历的是对角线的数量
        for (int i = 0; i < m + n - 1; i++) {
            if (i % 2 == 0) {
                // 起点
                int x = i < m ? i : m - 1;  // 左边是i，下边是m-1
                int y = i < m ? 0 : i - m + 1;  // 左边是0，下边是i-m+1
                while (x >= 0 && y < n) {
                    res[pos] = mat[x][y];
                    pos++;
                    x--;
                    y++;
                }
            } else {
                int x = i < n ? 0 : i - n + 1;  // 上边是0，右边是i-n+1
                int y = i < n ? i : n - 1;      // 上边是i，右边是n-1
                while (x < m && y >= 0) {
                    res[pos] = mat[x][y];
                    pos++;
                    x++;
                    y--;
                }
            }
        }
        return res;
    }


    public int[] solution0(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] res = new int[m * n];
        int pos = 0;
        for (int i = 0; i < m + n - 1; i++) {
            if (i % 2 == 0) {
                int x = i < m ? i : m - 1;
                int y = i < m ? 0 : i - m + 1;
                while (x >= 0 && y < n) {
                    res[pos++] = mat[x][y];
                    x--;
                    y++;
                }
            } else {
                int x = i < n ? 0 : i - n + 1;
                int y = i < n ? i : n - 1;
                while (x < m && y >= 0) {
                    x++;
                }
            }
        }
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
