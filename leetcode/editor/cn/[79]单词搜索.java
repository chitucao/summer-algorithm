//给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。 
//
// 单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。 
//
// 
//
// 示例 1： 
// 
// 
//输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = 
//"ABCCED"
//输出：true
// 
//
// 示例 2： 
// 
// 
//输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = 
//"SEE"
//输出：true
// 
//
// 示例 3： 
// 
// 
//输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = 
//"ABCB"
//输出：false
// 
//
// 
//
// 提示： 
//
// 
// m == board.length 
// n = board[i].length 
// 1 <= m, n <= 6 
// 1 <= word.length <= 15 
// board 和 word 仅由大小写英文字母组成 
// 
//
// 
//
// 进阶：你可以使用搜索剪枝的技术来优化解决方案，使其在 board 更大的情况下可以更快解决问题？ 
//
// Related Topics 数组 回溯 矩阵 👍 1483 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：回溯BFS
 */
class Solution {
    public boolean exist(char[][] board, String word) {
        return solution1(board, word);
    }

    int[][] dirs = new int[][]{{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    boolean[][] visited;

    /**
     * 回溯BFS
     * 时间复杂度 O(mn * 3^L)    L表示word的长度
     * 空间复杂度 O(mn)
     */
    public boolean solution1(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boolean result = bfs(board, word, i, j, 0);
                if (result) {
                    return true;
                }
            }
        }
        return false;
    }

    // 这里的k表示从k到n是否能够找到路径
    private boolean bfs(char[][] board, String word, int i, int j, int k) {
        int m = board.length;
        int n = board[0].length;

        if (board[i][j] != word.charAt(k)) {
            return false;
        } else if (k == word.length() - 1) {
            return true;
        }

        visited[i][j] = true;

        boolean result = false;
        for (int[] dir : dirs) {
            int i1 = i + dir[0];
            int j1 = j + dir[1];

            if (i1 >= 0 && i1 < m && j1 >= 0 && j1 < n) {
                if (!visited[i1][j1]) {
                    // 只要找到一个路径循环就可以提前返回
                    boolean flag = bfs(board, word, i1, j1, k + 1);
                    if (flag) {
                        result = true;
                        break;
                    }
                }
            }
        }

        visited[i][j] = false;
        return result;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
