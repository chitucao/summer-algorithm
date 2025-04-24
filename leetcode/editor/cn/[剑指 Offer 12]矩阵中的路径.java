//给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。 
//
// 单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。 
//
// 
//
// 例如，在下面的 3×4 的矩阵中包含单词 "ABCCED"（单词中的字母已标出）。 
//
// 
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
//输入：board = [["a","b"],["c","d"]], word = "abcd"
//输出：false
// 
//
// 
//
// 提示： 
//
// 
// 1 <= board.length <= 200 
// 1 <= board[i].length <= 200 
// board 和 word 仅由大小写英文字母组成 
// 
//
// 
//
// 注意：本题与主站 79 题相同：https://leetcode-cn.com/problems/word-search/ 
// Related Topics 数组 回溯 矩阵 👍 521 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：回溯
 */
class Solution {
    public boolean exist(char[][] board, String word) {
        return solution1(board, word);
    }

    /**
     * 回溯
     * 时间复杂度 O(m*n * k^3)   除去来的方向，剩下三个方向，一个k个字符 k^3，一共m*n个起点
     * 空间复杂度 O(k)           递归的深度，最大是k = m*n
     * #思路
     */
    public boolean solution1(char[][] board, String word) {
        char[] words = word.toCharArray();
        // 对所有的点进行dfs
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfs(board, words, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, char[] words, int i, int j, int k) {
        // 针对当前元素 索引越界或者当前元素不相等，直接返回
        if (i >= board.length || i < 0 || j >= board[0].length || j < 0 || board[i][j] != words[k]) {
            return false;
        }
        // 到这里说明相等，并且遍历到words中的最后一个元素
        if (k == words.length - 1) {
            return true;
        }
        board[i][j] = '\0';  // 经过的路径不再回去，给个特殊标记

        // 递归其它情况
        boolean res = dfs(board, words, i + 1, j, k + 1) || dfs(board, words, i - 1, j, k + 1)
                || dfs(board, words, i, j + 1, k + 1) || dfs(board, words, i, j - 1, k + 1);
        board[i][j] = words[k];  // 说明不符合，重置操作
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
