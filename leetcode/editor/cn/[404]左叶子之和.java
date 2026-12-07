//给定二叉树的根节点 root ，返回所有左叶子之和。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入: root = [3,9,20,null,null,15,7] 
//输出: 24 
//解释: 在这个二叉树中，有两个左叶子，分别是 9 和 15，所以返回 24
// 
//
// 示例 2: 
//
// 
//输入: root = [1]
//输出: 0
// 
//
// 
//
// 提示: 
//
// 
// 节点数在 [1, 1000] 范围内 
// -1000 <= Node.val <= 1000 
// 
//
// 
//
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 819 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/**
 * 解法1：dfs父节点处判断左孩子是否为叶子
 * 解法2：dfs当前节点处判断是否是左孩子，带一个父节点传递的是否左孩子标记  pf
 */
class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        return solution2(root);
    }

    /**
     * 父节点判断
     * 时间复杂度 O(n)  遍历所有的节点
     * 空间复杂度 O(logn)  递归栈的深度，树的高度
     */
    public int solution1(TreeNode root) {
        return dfs(root);
    }

    public int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 计算左节点的贡献值，这里同时包含左节点就是左叶子的情况
        int left = isLeaf(root.left) ? root.left.val : dfs(root.left);
        return left + dfs(root.right);
    }

    private boolean isLeaf(TreeNode root) {
        return root != null && root.left == null && root.right == null;
    }

    /**
    * 当前节点判断，将是否左孩子传递下去
    * 时间复杂度 O(n)  遍历所有的节点
    * 空间复杂度 O(logn)  递归栈的深度，树的高度
    */
    public int solution2(TreeNode root) {
        return dfs(root, false); // 题意中,根节点不参与统计,不是任何节点的左孩子
    }

    public int dfs(TreeNode root, boolean isLeaf) {
        if (root == null) {
            return 0;
        }
        // 左叶子的贡献值
        if (isLeaf && root.left == null && root.right == null) {
            return root.val;
        }
        return dfs(root.left, true) + dfs(root.right, false);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
