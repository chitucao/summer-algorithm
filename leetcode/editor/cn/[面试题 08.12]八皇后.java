//设计一种算法，打印 N 皇后在 N × N 棋盘上的各种摆法，其中每个皇后都不同行、不同列，也不在对角线上。这里的“对角线”指的是所有的对角线，不只是平分整
//个棋盘的那两条对角线。 
//
// 注意：本题相对原题做了扩展 
//
// 示例: 
//
//  输入：4
// 输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
// 解释: 4 皇后问题存在如下两个不同的解法。
//[
// [".Q..",  // 解法 1
//  "...Q",
//  "Q...",
//  "..Q."],
//
// ["..Q.",  // 解法 2
//  "Q...",
//  "...Q",
//  ".Q.."]
//]
// 
// Related Topics 数组 回溯 👍 128 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/**
 * 解法1：回溯
 */
class Solution {

    /**
     * 回溯
     * 时间复杂度 O(n!)
     * 空间复杂度 O(n)   哈希集合的长度
     * <p>
     * #思路
     * 按行回溯，每一行做列的选择；
     * 判断位置可以用三个哈希集合；
     */
    public List<List<String>> solveNQueens(int n) {
        return solution1(n);
    }

    HashSet<Integer> columns = new HashSet<>();
    HashSet<Integer> diagonal1 = new HashSet<>();
    HashSet<Integer> diagonal2 = new HashSet<>();
    int[] board;
    List<List<String>> res = new ArrayList<>();

    public List<List<String>> solution1(int n) {
        board = new int[n];
        Arrays.fill(board, -1);
        backtrack(0, n);
        return res;
    }

    private void backtrack(int row, int n) {
        if (row == n) {
            generateBoard(n);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (columns.contains(col)) {
                continue;
            }
            int sum = row + col;
            if (diagonal1.contains(sum)) {
                continue;
            }
            int sub = row - col;
            if (diagonal2.contains(sub)) {
                continue;
            }

            board[row] = col;
            columns.add(col);
            diagonal1.add(sum);
            diagonal2.add(sub);

            backtrack(row + 1, n);

            board[row] = -1;
            columns.remove(col);
            diagonal1.remove(sum);
            diagonal2.remove(sub);
        }
    }

    public void generateBoard(int n) {
        List<String> ans = new ArrayList<>();
        char[] rowLine;
        for (int i = 0; i < n; i++) {
            rowLine = new char[n];
            Arrays.fill(rowLine, '.');
            rowLine[board[i]] = 'Q';
            ans.add(new String(rowLine));
        }
        res.add(ans);
    }


}
//leetcode submit region end(Prohibit modification and deletion)
