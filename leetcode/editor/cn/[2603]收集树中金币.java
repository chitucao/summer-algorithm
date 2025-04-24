//给你一个 n 个节点的无向无根树，节点编号从 0 到 n - 1 。给你整数 n 和一个长度为 n - 1 的二维整数数组 edges ，其中 edges[
//i] = [ai, bi] 表示树中节点 ai 和 bi 之间有一条边。再给你一个长度为 n 的数组 coins ，其中 coins[i] 可能为 0 也可能为
// 1 ，1 表示节点 i 处有一个金币。
//
// 一开始，你需要选择树中任意一个节点出发。你可以执行下述操作任意次：
//
//
// 收集距离当前节点距离为 2 以内的所有金币，或者
// 移动到树中一个相邻节点。
//
//
// 你需要收集树中所有的金币，并且回到出发节点，请你返回最少经过的边数。
//
// 如果你多次经过一条边，每一次经过都会给答案加一。
//
//
//
// 示例 1：
//
//
//
// 输入：coins = [1,0,0,0,0,1], edges = [[0,1],[1,2],[2,3],[3,4],[4,5]]
//输出：2
//解释：从节点 2 出发，收集节点 0 处的金币，移动到节点 3 ，收集节点 5 处的金币，然后移动回节点 2 。
//
//
// 示例 2：
//
//
//
// 输入：coins = [0,0,0,1,1,0,0,1], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[5,6],[5
//,7]]
//输出：2
//解释：从节点 0 出发，收集节点 4 和 3 处的金币，移动到节点 2 处，收集节点 7 处的金币，移动回节点 0 。
//
//
//
//
// 提示：
//
//
// n == coins.length
// 1 <= n <= 3 * 10⁴
// 0 <= coins[i] <= 1
// edges.length == n - 1
// edges[i].length == 2
// 0 <= ai, bi < n
// ai != bi
// edges 表示一棵合法的树。
//
//
// Related Topics 树 图 拓扑排序 数组 👍 118 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * 解法1：两次拓扑排序
 */
class Solution {
    public int collectTheCoins(int[] coins, int[][] edges) {
        return solution1(coins, edges);
    }

    /**
     * 两次拓扑排序
     * 时间复杂度 O(n) 构建邻接表和两次拓扑排序都是n
     * 空间复杂度 O(n) 邻接表、度数统计和拓扑队列都是n
     *
     * #思路
     * 1.邻接矩阵转邻接表，统计每个顶点的度；
     * 2.第一次拓扑排序，不断删除图中度1为并且没有金币的节点，直到所有度为1的节点有金币；
     * 3.第二次拓扑排序，删除外面两层的顶点，最后的(顶点数-1)*2为答案；
     */
    public int solution1(int[] coins, int[][] edges) {
        int n = coins.length;

        // 邻接矩阵转邻接表，并统计每个节点的度
        List<Integer>[] vertices = new List[n];
        //  Arrays.fill(vertices, new ArrayList<Integer>());  x同一个引用
        for (int i = 0; i < n; ++i) {
            vertices[i] = new ArrayList<Integer>();
        }

        int[] degree = new int[n];

        for (int[] edge : edges) {
            int x = edge[0];
            int y = edge[1];
            vertices[x].add(y);
            vertices[y].add(x);
            degree[x]++;
            degree[y]++;
        }

        int rest = n;

        // 不断删除所有度为0并且没有金币的节点
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (degree[i] == 1 && coins[i] == 0) {
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) {
            int x = queue.poll();
            --degree[x];
            --rest;

            for (int y : vertices[x]) {
                --degree[y];
                if (degree[y] == 1 && coins[y] == 0) {
                    queue.add(y);
                }
            }
        }

        // 删除外面两层的顶点
        for (int i = 0; i < 2; i++) {
            queue = new LinkedList<>();
            // 删除最外层度为1的
            for (int j = 0; j < n; j++) {
                if (degree[j] == 1) {
                    queue.add(j);
                }
            }
            while (!queue.isEmpty()) {
                int x = queue.poll();
                --degree[x];
                --rest;
                if (i == 1) {
                    continue;
                }
                // 相邻的边度数设置为1，作为下一次删除
                for (int y : vertices[x]) {
                    --degree[y];
                }
            }
        }


        return rest == 0 ? 0 : (rest - 1) * 2;

    }
}
//leetcode submit region end(Prohibit modification and deletion)
