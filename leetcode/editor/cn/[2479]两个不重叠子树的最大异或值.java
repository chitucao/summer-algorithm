//有一个无向树，有 n 个节点，节点标记为从 0 到 n - 1。给定整数 n 和一个长度为 n - 1 的 2 维整数数组 edges，其中 edges[
//i] = [ai, bi] 表示在树中的节点 ai 和 bi 之间有一条边。树的根节点是标记为 0 的节点。 
//
// 每个节点都有一个相关联的 值。给定一个长度为 n 的数组 values，其中 values[i] 是第 i 个节点的 值。 
//
// 选择任意两个 不重叠 的子树。你的 分数 是这些子树中值的和的逐位异或。 
//
// 返回你能达到的最大分数。如果不可能找到两个不重叠的子树，则返回 0。 
//
// 注意： 
//
// 
// 节点的 子树 是由该节点及其所有子节点组成的树。 
// 如果两个子树不共享 任何公共 节点，则它们是 不重叠 的。 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入: n = 6, edges = [[0,1],[0,2],[1,3],[1,4],[2,5]], values = [2,8,3,6,2,5]
//输出: 24
//解释: 节点 1 的子树的和值为 16，而节点 2 的子树的和值为 8，因此选择这些节点将得到 16 XOR 8 = 24 的分数。可以证明，这是我们能得到
//的最大可能分数。
// 
//
// 示例 2： 
// 
// 
//输入: n = 3, edges = [[0,1],[1,2]], values = [4,6,1]
//输出: 0
//解释: 不可能选择两个不重叠的子树，所以我们只返回 0。
// 
//
// 
//
// 提示： 
//
// 
// 2 <= n <= 5 * 10⁴ 
// edges.length == n - 1 
// 0 <= ai, bi < n 
// values.length == n 
// 1 <= values[i] <= 10⁹ 
// 保证 edges 代表一个有效的树。 
// 
//
// Related Topics 树 深度优先搜索 图 字典树 👍 3 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public long maxXor(int n, int[][] edges, int[] values) {

    }
}
//leetcode submit region end(Prohibit modification and deletion)
