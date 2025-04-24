//给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。
//
// 岛屿总是被水包围，并且每座岛屿只能由水平方向和/或竖直方向上相邻的陆地连接形成。
//
// 此外，你可以假设该网格的四条边均被水包围。
//
//
//
// 示例 1：
//
//
//输入：grid = [
//  ["1","1","1","1","0"],
//  ["1","1","0","1","0"],
//  ["1","1","0","0","0"],
//  ["0","0","0","0","0"]
//]
//输出：1
//
//
// 示例 2：
//
//
//输入：grid = [
//  ["1","1","0","0","0"],
//  ["1","1","0","0","0"],
//  ["0","0","1","0","0"],
//  ["0","0","0","1","1"]
//]
//输出：3
//
//
//
//
// 提示：
//
//
// m == grid.length
// n == grid[i].length
// 1 <= m, n <= 300
// grid[i][j] 的值为 '0' 或 '1'
//
// Related Topics 深度优先搜索 广度优先搜索 并查集 数组 矩阵 👍 1536 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.LinkedList;
import java.util.Queue;

/**
 * 解法1：dfs
 * 解法2：bfs
 * 解法3：并查集
 */
class Solution {
    public int numIslands(char[][] grid) {
        return solution0(grid);
    }

    /**
     * dfs
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * <p>
     * #思路
     * 暴力遍历，发现一个岛屿时，对相邻的岛屿进行dfs深度优先搜索，将相邻的值改为0；
     * 最终岛屿的数量就是深度优先搜索的次数；
     */
    public int solution1(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;

        int ans = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == '1') {
                    ans++;
                    dfs(grid, i, j);
                }
            }
        }
        return ans;
    }

    private void dfs(char[][] grid, int row, int column) {
        int rows = grid.length;
        int columns = grid[0].length;

        // 如果超过搜索范围或者遇到0边界，直接返回
        if (row < 0 || column < 0 || row >= rows || column >= columns || grid[row][column] == '0') {
            return;
        }

        // 将1位置改为0
        grid[row][column] = '0';
        dfs(grid, row - 1, column);
        dfs(grid, row + 1, column);
        dfs(grid, row, column - 1);
        dfs(grid, row, column + 1);
    }

    /**
     * bfs
     * 时间复杂度 O(mn)
     * 空间复杂度 O(Min(m,n))
     * <p>
     * #思路
     * 如果一个位置为 1，则将其加入队列，开始进行广度优先搜索。
     * 在广度优先搜索的过程中，每个搜索到的 1 都会被重新标记为 0。直到队列为空，搜索结束。
     * 这里有一个计算元素下标的过程，主要就是列数*行号+列，加入队列后计算出其他下标的位置继续广度优先
     */
    public int solution2(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int columns = grid[0].length;

        int ans = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == '1') {
                    ans++;
                    grid[row][column] = '0';

                    Queue<Integer> neighbors = new LinkedList<>();
                    neighbors.add(row * columns + column);      // 当前元素的位置
                    while (!neighbors.isEmpty()) {
                        int idx = neighbors.remove();

                        int r = idx / columns;
                        int c = idx % columns;

                        if (r - 1 >= 0 && grid[r - 1][c] == '1') {
                            neighbors.add((r - 1) * columns + c);
                            grid[r - 1][c] = '0';
                        }

                        if (r + 1 < rows && grid[r + 1][c] == '1') {
                            neighbors.add((r + 1) * columns + c);
                            grid[r + 1][c] = '0';
                        }

                        if (c - 1 >= 0 && grid[r][c - 1] == '1') {
                            neighbors.add(r * columns + c - 1);
                            grid[r][c - 1] = '0';
                        }

                        if (c + 1 < columns && grid[r][c + 1] == '1') {
                            neighbors.add(r * columns + c + 1);
                            grid[r][c + 1] = '0';
                        }
                    }
                }
            }
        }
        return ans;
    }

    /**
     * 并查集
     * 时间复杂度 O(mn * α(mn))
     * 空间复杂度 O(mn)
     * #思路
     * 并查集使用QuickUnion，增减一个count记录岛屿数量，初始化为所有1的数量，每次合并之后count-1；
     * 暴力遍历所有元素，合并四周元素为1的元素；
     */
    class UnionFind {
        int count;  // 岛屿数量
        int[] parent;
        int[] rank;

        public UnionFind(char[][] grid) {
            count = 0;
            int rows = grid.length;
            int columns = grid[0].length;
            parent = new int[rows * columns];
            rank = new int[rows * columns];

            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    if (grid[row][column] == '1') {
                        parent[row * columns + column] = row * columns + column;  // 注意这里只对需要合并的元素需要初始化
                        count++;
                    }
                    rank[row * columns + column] = 0;  // 注意这里只对需要合并的元素需要初始化
                }
            }
        }

        public int getCount() {
            return this.count;
        }

        public void union(int p, int q) {
            int pRoot = find(p);
            int qRoot = find(q);
            if (pRoot == qRoot) {
                return;
            }
            if (rank[pRoot] < rank[qRoot]) {
                parent[pRoot] = qRoot;
            } else if (rank[pRoot] > rank[qRoot]) {
                parent[qRoot] = pRoot;
            } else {
                parent[pRoot] = qRoot;
                rank[qRoot] += 1;
            }
            --count;
        }

        private int find(int p) {
            while (p != parent[p]) {
                parent[p] = parent[parent[p]];
                p = parent[p];
            }
            return parent[p];
        }
    }

    public int solution3(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        UnionFind uf = new UnionFind(grid);
        int rows = grid.length;
        int columns = grid[0].length;

        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == '1') {
                    grid[row][column] = 0;  // 注意需要将当前元素设置为0，防止下次合并
                    if (row - 1 >= 0 && grid[row - 1][column] == '1') {
                        uf.union(row * columns + column, (row - 1) * columns + column);
                    }
                    if (row + 1 < rows && grid[row + 1][column] == '1') {
                        uf.union(row * columns + column, (row + 1) * columns + column);
                    }
                    if (column - 1 >= 0 && grid[row][column - 1] == '1') {
                        uf.union(row * columns + column, row * columns + column - 1);
                    }
                    if (column + 1 < columns && grid[row][column + 1] == '1') {
                        uf.union(row * columns + column, row * columns + column + 1);
                    }
                }
            }
        }
        return uf.getCount();
    }

    public int solution0(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    dfs0(grid, i, j);
                    ans++;
                }
            }
        }

        return ans;
    }

    private void dfs0(char[][] grid, int i, int j) {
        int m = grid.length;
        int n = grid[0].length;

        if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] == '0') {
            return;
        }

        grid[i][j] = '0';
        dfs0(grid, i - 1, j);
        dfs0(grid, i + 1, j);
        dfs0(grid, i, j + 1);
        dfs0(grid, i, j - 1);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
