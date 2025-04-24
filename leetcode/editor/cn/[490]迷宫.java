//由空地（用 0 表示）和墙（用 1 表示）组成的迷宫 maze 中有一个球。球可以途经空地向 上、下、左、右 四个方向滚动，且在遇到墙壁前不会停止滚动。当球
//停下时，可以选择向下一个方向滚动。
//
// 
// 
// 
// 给你一个大小为 m x n 的迷宫 maze ，以及球的初始位置 start 和目的地 destination ，其中 start = [
//startrow, startcol] 且 destination = [destinationrow, destinationcol] 。请你判断球能否在目的地停下：如果可以
//，返回 true ；否则，返回 false 。 
// 
// 
// 
//
// 你可以 假定迷宫的边缘都是墙壁（参考示例）。 
//
// 
//
// 示例 1： 
// 
// 
//输入：maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], 
//start = [0,4], destination = [4,4]
//输出：true
//解释：一种可能的路径是 : 左 -> 下 -> 左 -> 下 -> 右 -> 下 -> 右。
// 
//
// 示例 2： 
// 
// 
//输入：maze = [[0,0,1,0,0],[0,0,0,0,0],[0,0,0,1,0],[1,1,0,1,1],[0,0,0,0,0]], 
//start = [0,4], destination = [3,2]
//输出：false
//解释：不存在能够使球停在目的地的路径。注意，球可以经过目的地，但无法在那里停驻。
// 
//
// 示例 3： 
//
// 
//输入：maze = [[0,0,0,0,0],[1,1,0,0,1],[0,0,0,0,0],[0,1,0,0,1],[0,1,0,0,0]], 
//start = [4,3], destination = [0,1]
//输出：false
// 
//
// 
//
// 提示： 
//
// 
// m == maze.length 
// n == maze[i].length 
// 1 <= m, n <= 100 
// maze[i][j] is 0 or 1. 
// start.length == 2 
// destination.length == 2 
// 0 <= startrow, destinationrow <= m 
// 0 <= startcol, destinationcol <= n 
// 球和目的地都在空地上，且初始时它们不在同一位置 
// 迷宫 至少包括 2 块空地 
// 
//
// Related Topics 深度优先搜索 广度优先搜索 图 👍 153 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import javax.swing.table.TableCellRenderer;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 解法1：回溯dfs
 * 解法2：队列bfs
 */
class Solution {
    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        return solution0(maze, start, destination);
    }

    /**
     * 回溯dfs
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 注意这里是碰到边才可以停止，所以回溯到碰到边为止
     */
    public boolean solution1(int[][] maze, int[] start, int[] destination) {
        int m = maze.length;
        int n = maze[0].length;

        boolean[][] visited = new boolean[m][n];
        return dfs(maze, start, destination, visited);
    }

    public boolean dfs(int[][] maze, int[] start, int[] destination, boolean[][] visited) {
        // 终止条件 位置已经访问过或者到达终点
        if (visited[start[0]][start[1]]) {
            return false;
        }
        if (start[0] == destination[0] && start[1] == destination[1]) {
            return true;
        }

        visited[start[0]][start[1]] = true;

        int r = start[1] + 1, l = start[1] - 1, u = start[0] - 1, d = start[0] + 1;

        // right
        while (r < maze[0].length && maze[start[0]][r] == 0) {
            r++;
        }
        // 向右走到头然后用该点dfs
        if (dfs(maze, new int[]{start[0], r - 1}, destination, visited)) {   // 这里r=n
            return true;
        }

        // left
        while (l >= 0 && maze[start[0]][l] == 0) {
            l--;
        }
        if (dfs(maze, new int[]{start[0], l + 1}, destination, visited)) {   // 这里l=-1
            return true;
        }

        // up
        while (u >= 0 && maze[u][start[1]] == 0) {
            u--;
        }
        if (dfs(maze, new int[]{u + 1, start[1]}, destination, visited)) {
            return true;
        }

        // down
        while (d < maze.length && maze[d][start[1]] == 0) {
            d++;
        }
        if (dfs(maze, new int[]{d - 1, start[1]}, destination, visited)) {
            return true;
        }

        return false;
    }

    /**
     * 队列bfs
     * 时间复杂度 O(mn)
     * 空间复杂度 O(mn)
     * #思路
     * 这里是先到达四个方向，然后继续遍历四个方向
     */
    public boolean solution2(int[][] maze, int[] start, int[] destination) {
        int[][] directs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        Queue<int[]> queue = new LinkedList<>();
        queue.add(start);

        boolean[][] visted = new boolean[maze.length][maze[0].length];
        visted[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            int[] pos = queue.poll();

            if (pos[0] == destination[0] && pos[1] == destination[1]) {
                return true;
            }

            // 四个方向走到头
            for (int[] direct : directs) {
                int x = pos[0] + direct[0];
                int y = pos[1] + direct[1];

                while (x >= 0 && x < maze.length && y >= 0 && y < maze[0].length && maze[x][y] == 0) {
                    x += direct[0];
                    y += direct[1];
                }

                if (!visted[x - direct[0]][y - direct[1]]) {
                    queue.add(new int[]{x - direct[0], y - direct[1]}); // 下一个bfs的点
                    visted[x - direct[0]][y - direct[1]] = true;
                }
            }
        }
        return false;
    }

    private boolean dfs0(int[][] maze, int[] start, int[] destination, boolean[][] visted) {
        if (visted[start[0]][start[1]]) {
            return false;
        }
        if (start[0] == destination[0] && start[1] == destination[1]) {
            return true;
        }

        visted[start[0]][start[1]] = true;  // 这里其实只有边界处参与判断

        int l = start[1] - 1;
        int r = start[1] + 1;
        int u = start[0] - 1;
        int d = start[0] + 1;

        while (l >= 0 && maze[start[0]][l] != 1) {
            l--;
        }
        if (dfs(maze, new int[]{start[0], l + 1}, destination, visted)) {
            return true;
        }

        while (r < maze[0].length && maze[start[0]][r] != 1) {
            r++;
        }
        if (dfs(maze, new int[]{start[0], r - 1}, destination, visted)) {
            return true;
        }

        while (u >= 0 && maze[u][start[1]] != 1) {
            u--;
        }
        if (dfs(maze, new int[]{u + 1, start[1]}, destination, visted)) {
            return true;
        }

        while (d < maze.length && maze[d][start[1]] != 1) {
            d++;
        }
        if (dfs(maze, new int[]{d - 1, start[1]}, destination, visted)) {
            return true;
        }

        return false;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
