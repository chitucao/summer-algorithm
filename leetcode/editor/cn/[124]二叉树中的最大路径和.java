//路径 被定义为一条从树中任意节点出发，沿父节点-子节点连接，达到任意节点的序列。同一个节点在一条路径序列中 至多出现一次 。该路径 至少包含一个 节点，且不
//一定经过根节点。
//
// 路径和 是路径中各节点值的总和。
//
// 给你一个二叉树的根节点 root ，返回其 最大路径和 。
//
//
//
// 示例 1：
//
//
//输入：root = [1,2,3]
//输出：6
//解释：最优路径是 2 -> 1 -> 3 ，路径和为 2 + 1 + 3 = 6
//
// 示例 2：
//
//
//输入：root = [-10,9,20,null,null,15,7]
//输出：42
//解释：最优路径是 15 -> 20 -> 7 ，路径和为 15 + 20 + 7 = 42
//
//
//
//
// 提示：
//
//
// 树中节点数目范围是 [1, 3 * 10⁴]
// -1000 <= Node.val <= 1000
//
// Related Topics 树 深度优先搜索 动态规划 二叉树 👍 1411 👎 0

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
 * 解法1：递归
 */
class Solution {
    public int maxPathSum(TreeNode root) {
        solution0(root);
        return maxPathSum0;
    }

    /**
     * 递归
     * 时间复杂度 O(n)   其中n是二叉树中节点个数，对于每个节点访问不超过2次；
     * 空间复杂度 O(n)   递归调用层数即二叉树的高度，最坏情况是链表
     * <p>
     * #思路
     * 定义最大贡献值：最大贡献值，具体而言，就是在以该节点为根节点的子树中寻找以该节点为起点的一条路径，使得该路径上的节点值之和最大。
     * <p>
     * 1.计算每个节点的最大贡献值，等于该节点的值+左右节点中的大的那个值；
     * 2.递归的结果返回每个节点的最大贡献值，结算父节点最大贡献值的时候先需要计算子节点；
     * 3.每次递归过程中更新最大路径和（父节点+左右节点的最大贡献值）；
     * 注意子节点的贡献值若是小于0，则不需要计入最大贡献值
     */
    public int maxPathSum = Integer.MIN_VALUE;

    // 该方法返回的是当前节点最大贡献值（节点的值+左右最大的那个）
    public int solution1(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // 这里注意若一个节点的子节点的贡献值小于0，则不需要计入最大贡献值
        int leftGain = Math.max(solution1(node.left), 0);
        int rightGain = Math.max(solution1(node.right), 0);

        // 这里是全局的贡献值，是当前节点+左+右
        int curPathSum = node.val + leftGain + rightGain;
        maxPathSum = Math.max(maxPathSum, curPathSum);

        // 这里需要返回当前节点的最大贡献值，只需要和一边连接就行了
        return node.val + Math.max(leftGain, rightGain);
    }

    public int maxPathSum0 = Integer.MIN_VALUE;

    public int solution0(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftGain = Math.max(solution0(root.left), 0);
        int rightGain = Math.max(solution0(root.right), 0);

        int curGain = root.val + leftGain + rightGain;
        maxPathSum0 = Math.max(curGain, maxPathSum0);

        return root.val + Math.max(leftGain, rightGain);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
