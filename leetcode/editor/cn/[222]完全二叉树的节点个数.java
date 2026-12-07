//给你一棵 完全二叉树 的根节点 root ，求出该树的节点个数。 
//
// 完全二叉树 的定义如下：在完全二叉树中，除了最底层节点可能没填满外，其余每层节点数都达到最大值，并且最下面一层的节点都集中在该层最左边的若干位置。若最底层
//为第 h 层（从第 0 层开始），则该层包含 1~ 2ʰ 个节点。 
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [1,2,3,4,5,6]
//输出：6
// 
//
// 示例 2： 
//
// 
//输入：root = []
//输出：0
// 
//
// 示例 3： 
//
// 
//输入：root = [1]
//输出：1
// 
//
// 
//
// 提示： 
//
// 
// 树中节点的数目范围是[0, 5 * 10⁴] 
// 0 <= Node.val <= 5 * 10⁴ 
// 题目数据保证输入的树是 完全二叉树 
// 
//
// 
//
// 进阶：遍历树来统计节点是一种时间复杂度为 O(n) 的简单解决方案。你可以设计一个更快的算法吗？ 
//
// Related Topics 位运算 树 二分查找 二叉树 👍 1338 👎 0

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
 * 解法1：递归公式剪枝
 */
class Solution {
    public int countNodes(TreeNode root) {
        return solution1(root);
    }

    /**
    * 递归公式剪枝
    * 时间复杂度 O(log²n)
    * 空间复杂度 O(logn)
    * #思路 利用完全二叉树性质：最左深度 == 最右深度 时为满二叉树，直接套公式
    */
    public int solution1(TreeNode root) {
        if (root == null) {
            return 0;
        }

        // 这里有个可以减枝的情况，就是左右边长度一致就是完全二叉树，可以使用公式，n->logn
        int lh = 0, rh = 0;
        // 这里从根节点开始出发
        for (TreeNode left = root; left != null; left = left.left) {
            lh++;
        }
        for (TreeNode right = root; right != null; right = right.right) {
            rh++;
        }
        if (lh == rh) {
            return (1 << lh) - 1; // 注意加括号,位运算的优先级比较低
        }

        return 1 + solution1(root.left) + solution1(root.right);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
