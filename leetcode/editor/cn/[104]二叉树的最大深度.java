//给定一个二叉树，找出其最大深度。
//
// 二叉树的深度为根节点到最远叶子节点的最长路径上的节点数。
//
// 说明: 叶子节点是指没有子节点的节点。
//
// 示例：
//给定二叉树 [3,9,20,null,null,15,7]，
//
//     3
//   / \
//  9  20
//    /  \
//   15   7
//
// 返回它的最大深度 3 。
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 1011 👎 0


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
 * 解法1：递归DFS
 *
 * @other 最小深度 [111]二叉树的最小深度
 */
class Solution {

    public int maxDepth(TreeNode root) {
        return solution0(root);
    }

    /**
     * 递归
     * 时间复杂度O(n)        每个节点都会被遍历到
     * 空间复杂度O(logn)     这里是栈空间的消耗，也就是高度
     * 也就是左节点或者右节点遍历下来的最大高度+1
     */
    public int solution1(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return Math.max(solution1(node.left), solution1(node.right)) + 1;
    }

    public int solution0(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(solution0(root.left), solution0(root.right)) + 1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
