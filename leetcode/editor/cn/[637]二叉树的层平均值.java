//给定一个非空二叉树的根节点 root , 以数组的形式返回每一层节点的平均值。与实际答案相差 10⁻⁵ 以内的答案可以被接受。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：root = [3,9,20,null,null,15,7]
//输出：[3.00000,14.50000,11.00000]
//解释：第 0 层的平均值为 3,第 1 层的平均值为 14.5,第 2 层的平均值为 11 。
//因此返回 [3, 14.5, 11] 。
// 
//
// 示例 2: 
//
// 
//
// 
//输入：root = [3,9,20,15,7]
//输出：[3.00000,14.50000,11.00000]
// 
//
// 
//
// 提示： 
//
// 
//
// 
// 树中节点数量在 [1, 10⁴] 范围内 
// -2³¹ <= Node.val <= 2³¹ - 1 
// 
//
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 572 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode() {}
 * TreeNode(int val) { this.val = val; }
 * TreeNode(int val, TreeNode left, TreeNode right) {
 * this.val = val;
 * this.left = left;
 * this.right = right;
 * }
 * }
 */

/**
 * 解法1：BFS pf
 * 解法2：DFS
 * 空间看树的形状：完全二叉树最宽一层约 n/2，DFS 更省；退化成链的树高度是 n，BFS 更省。
 *
 */
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        return solution2(root);
    }

    /**
     * bfs层序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public List<Double> solution1(TreeNode root) {
        List<Double> res = new ArrayList();
        Queue<TreeNode> queue = new ArrayDeque();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            long sum = 0; // 防止溢出
            for (int i = 0; i < size; i++) {
                TreeNode cur = queue.poll();
                sum += cur.val;
                if (cur.left != null) {
                    queue.offer(cur.left);
                }
                if (cur.right != null) {
                    queue.offer(cur.right);
                }
            }
            res.add((double) sum / size);
        }

        return res;

    }

    /**
     * dfs层序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public List<Double> solution2(TreeNode root) {
        List<Long> sums = new ArrayList();
        List<Integer> counts = new ArrayList();
        dfs(root, 0, sums, counts);

        List<Double> res = new ArrayList();
        for (int i = 0; i < sums.size(); i++) {
            res.add((double) sums.get(i) / counts.get(i));
        }
        return res;
    }

    public void dfs(TreeNode root, int depth, List<Long> sums, List<Integer> counts) {
        if (root == null) {
            return;
        }
        if (sums.size() == depth) {
            sums.add((long) root.val);
            counts.add(1);
        } else {
            sums.set(depth, sums.get(depth) + root.val); // 这里第一位就是long,不需要重新强转了
            counts.set(depth, counts.get(depth) + 1);
        }
        dfs(root.left, depth + 1, sums, counts);
        dfs(root.right, depth + 1, sums, counts);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
