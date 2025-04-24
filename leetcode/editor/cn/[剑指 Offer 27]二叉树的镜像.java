//请完成一个函数，输入一个二叉树，该函数输出它的镜像。 
//
// 例如输入： 
//
// 4 
// / \ 
// 2 7 
// / \ / \ 
//1 3 6 9 
//镜像输出： 
//
// 4 
// / \ 
// 7 2 
// / \ / \ 
//9 6 3 1 
//
// 
//
// 示例 1： 
//
// 输入：root = [4,2,7,1,3,6,9]
//输出：[4,7,2,9,6,3,1]
// 
//
// 
//
// 限制： 
//
// 0 <= 节点个数 <= 1000 
//
// 注意：本题与主站 226 题相同：https://leetcode-cn.com/problems/invert-binary-tree/ 
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 215 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 * int val;
 * TreeNode left;
 * TreeNode right;
 * TreeNode(int x) { val = x; }
 * }
 */


/**
 * 解法1：递归(深度优先)
 */
class Solution {
    public TreeNode mirrorTree(TreeNode root) {
        return solution1(root);
    }

    /**
     * 递归（深度优先）
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.翻转当前节点的时候先翻转子节点，然后镜像当前节点的关系；
     */
    public TreeNode solution1(TreeNode root) {
        if (root == null) {
            return root;
        }
        TreeNode left = solution1(root.left);
        TreeNode right = solution1(root.right);
        root.left = right;
        root.right = left;
        return root;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
