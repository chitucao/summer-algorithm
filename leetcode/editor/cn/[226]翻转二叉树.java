//翻转一棵二叉树。
//
// 示例：
//
// 输入：
//
//      4
//   /   \
//  2     7
// / \   / \
//1   3 6   9
//
// 输出：
//
//      4
//   /   \
//  7     2
// / \   / \
//9   6 3   1
//
// 备注:
//这个问题是受到 Max Howell 的 原问题 启发的 ：
//
// 谷歌：我们90％的工程师使用您编写的软件(Homebrew)，但是您却无法在面试时在白板上写出翻转二叉树这道题，这太糟糕了。
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 1099 👎 0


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
 * 解法1：递归dfs
 */
class Solution {

    public TreeNode invertTree(TreeNode root) {
        return solution0(root);
    }

    /**
     * 递归
     * 时间复杂度O(n)
     * 空间复杂度O(n)  栈空间的消耗，即为二叉树的高度，最好O(logn)，最坏O(n)
     * #思路
     * 1.递归，反转当前节点的时候先反转子节点；
     * 2.然后反转当前节点和子节点的关系；
     * 3.返回当前节点；
     */
    public TreeNode solution1(TreeNode node) {
        if (node == null) {
            return node;
        }

        TreeNode left = solution1(node.left);
        TreeNode right = solution1(node.right);

        node.left = right;
        node.right = left;
        return node;
    }

    public TreeNode solution0(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode left = solution0(root.left);
        TreeNode right = solution0(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
