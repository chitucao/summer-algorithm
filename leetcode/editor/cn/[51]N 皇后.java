//n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。
//
// 给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。
//
//
//
// 每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。
//
//
//
// 示例 1：
//
//
//输入：n = 4
//输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
//解释：如上图所示，4 皇后问题存在两个不同的解法。
//
//
// 示例 2：
//
//
//输入：n = 1
//输出：[["Q"]]
//
//
//
//
// 提示： 。
//
//
// 1 <= n <= 9
// 皇后彼此不能相互攻击，也就是说：任何两个皇后都不能处于同一条横行、纵行或斜线上。
//
//
//
// Related Topics 数组 回溯 👍 1083 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * 解法1：回溯（哈希集合判断位置）
 * 解法2：位运算回溯
 */
class Solution {
    public List<List<String>> solveNQueens(int n) {
        return solution2(n);
    }

    int[] board;
    List<List<String>> res = new ArrayList<>();
    HashSet<Integer> cols = new HashSet<>();
    HashSet<Integer> sums = new HashSet<>();
    HashSet<Integer> subs = new HashSet<>();

    /**
     * 集合回溯
     * 时间复杂度 O(n!)
     * 空间复杂度 O(n)
     * #思路
     * <p>
     * 回溯的是行，选择的是列；
     * <p>
     * 从上到下，每一行选择一个位置放入元素，需要满足列和对角线上的元素不能重复；
     * 使用一个数组记录一次的数据，索引代表行，值代表列；
     * <p>
     * 列不重复：使用一个哈希集合判重；
     * 右撇对角线不重复：row - column相等，使用一个哈希集合判重
     * 左撇对角线不重复：row + column相等，使用一个哈希集合判重；
     */
    public List<List<String>> solution1(int n) {
        board = new int[n];   // 一种解法，索引代表行，值代表列
        Arrays.fill(board, -1);
        backtrack(n, 0);
        return res;
    }

    private void backtrack(int n, int row) {
        if (row == n) {     // n行都填充完，表示回溯结束
            List<String> once = generateBoard(board);
            res.add(once);
            return;
        }

        // 这里是遍历所有的列
        for (int col = 0; col < n; col++) {
            if (cols.contains(col)) {
                continue;
            }
            int sub = row - col;
            if (subs.contains(sub)) {
                continue;
            }
            int sum = row + col;
            if (sums.contains(sum)) {
                continue;
            }

            board[row] = col;

            cols.add(col);
            subs.add(sub);
            sums.add(sum);

            backtrack(n, row + 1);  // 进入下一行

            // 递归到底时会return的，也就是row==n的时候,然后会执行这里的代码
            // 撤销
            board[row] = -1;
            cols.remove(col);
            subs.remove(sub);
            sums.remove(sum);
        }
    }

    private List<String> generateBoard(int[] board) {
        int n = board.length;
        List<String> res = new ArrayList<>();

        char[] rowLine; // 每一行的数据，使用char数组
        for (int row = 0; row < n; row++) {
            rowLine = new char[n];
            Arrays.fill(rowLine, '.');
            rowLine[board[row]] = 'Q';
            res.add(new String(rowLine));
        }
        return res;
    }

    /**
     * 位运算回溯
     * 时间复杂度 O(n!)
     * 空间复杂度 O(n)
     */
    public List<List<String>> solution2(int n) {
        int[] queens = new int[n];
        Arrays.fill(queens, -1);
        List<List<String>> solutions = new ArrayList<List<String>>();
        solve(solutions, queens, n, 0, 0, 0, 0);
        return solutions;
    }

    private void solve(List<List<String>> solutions, int[] queens, int n, int row, int columns, int diagonals1, int diagonals2) {
        if (row == n) {
            List<String> board = generateBoard(queens, n);
            solutions.add(board);
        } else {
            int availablePositions = ((1 << n) - 1) & (~(columns | diagonals1 | diagonals2));
            while (availablePositions != 0) {
                int position = availablePositions & (-availablePositions);
                availablePositions = availablePositions & (availablePositions - 1);
                int column = Integer.bitCount(position - 1);
                queens[row] = column;
                solve(solutions, queens, n, row + 1, columns | position, (diagonals1 | position) << 1, (diagonals2 | position) >> 1);
                queens[row] = -1;
            }
        }
    }

    private List<String> generateBoard(int[] queens, int n) {
        List<String> board = new ArrayList<String>();
        for (int i = 0; i < n; i++) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[queens[i]] = 'Q';
            board.add(new String(row));
        }
        return board;
    }

    public List<List<String>> solution0(int n) {
        board = new int[n];
        Arrays.fill(board, -1);
        backTrack0(n, 0);
        return res;
    }

    private void backTrack0(int n, int row) {
        if (row == n) {
            List<String> curBoard = generateBoard0();
            res.add(curBoard);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (cols.contains(col)) {
                continue;
            }
            int sum = col + row;
            if (sums.contains(sum)) {
                continue;
            }
            int sub = col - row;
            if (subs.contains(sub)) {
                continue;
            }

            board[row] = col;
            cols.add(col);
            sums.add(sum);
            subs.add(sub);

            backTrack0(n, row + 1);

            board[row] = -1;
            cols.remove(col);
            sums.remove(sum);
            subs.remove(sub);
        }
    }

    private List<String> generateBoard0() {
        int n = board.length;
        List<String> curBoard = new ArrayList<>();
        char[] rowLine;
        for (int i = 0; i < n; i++) {
            rowLine = new char[n];
            Arrays.fill(rowLine, '.');
            rowLine[board[i]] = 'Q';
            curBoard.add(new String(rowLine));
        }
        return curBoard;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
