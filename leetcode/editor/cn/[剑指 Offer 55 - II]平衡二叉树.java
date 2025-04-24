//输入一棵二叉树的根节点，判断该树是不是平衡二叉树。如果某二叉树中任意节点的左右子树的深度相差不超过1，那么它就是一棵平衡二叉树。 
//
// 
//
// 示例 1: 
//
// 给定二叉树 [3,9,20,null,null,15,7] 
//
// 
//    3
//   / \
//  9  20
//    /  \
//   15   7 
//
// 返回 true 。 
// 
//示例 2: 
//
// 给定二叉树 [1,2,2,3,3,null,null,4,4] 
//
// 
//       1
//      / \
//     2   2
//    / \
//   3   3
//  / \
// 4   4
// 
//
// 返回 false 。 
//
// 
//
// 限制： 
//
// 
// 0 <= 树的结点个数 <= 10000 
// 
//
// 注意：本题与主站 110 题相同：https://leetcode-cn.com/problems/balanced-binary-tree/ 
//
// 
// Related Topics 树 深度优先搜索 二叉树 👍 236 👎 0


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
 * 解法1：DFS计算高度（从上到下）
 * 解法2：DFS计算高度（从下到上）
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        return solution0(root);
    }

    /**
     * 递归（自顶向下）
     * 时间复杂度 O(n^2) 遍历到每个节点，对每个节点进行height调用
     * 空间复杂度 O(n)   递归的深度
     * <p>
     * #思路
     * 1.是否平衡表示当前节点左右高度差不超过1并且递归检查左右节点是否是平衡的；
     * 2.使用一个height函数计算每层的高度
     * #Tip
     * a.由于是自顶向下的，每个节点可能会多次执行height函数，最底下的可能会重复执行n次
     */
    public boolean solution1(TreeNode root) {
        if (root == null) {
            return true;
        } else {
            return Math.abs(height(root.left) - height(root.right)) <= 1 && solution1(root.left) && solution1(root.right);
        }
    }

    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        } else {
            return Math.max(height(node.left), height(node.right)) + 1;
        }
    }


    /**
     * 递归（自底向上）
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.自底向上计算高度，先判断子节点的平衡性，如果不平衡直接返回-1，父节点也就不平衡，最后判断最终高度>=0
     * #Tip
     * a.由于是自底向上，每个节点计算高度和处理平衡只需要处理一次
     */
    public boolean solution2(TreeNode root) {
        return downToTopHeight(root) >= 0;
    }

    // 返回二叉树的高度，如果是不平衡的，直接返回-1
    private int downToTopHeight(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int leftHeight = downToTopHeight(node.left);
        int rightHeight = downToTopHeight(node.right);
        if (leftHeight == -1 || rightHeight == -1 || Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }
        return Math.max(leftHeight, rightHeight) + 1;
    }

    public boolean solution0(TreeNode root) {
//        if (root == null) {
//            return true;
//        }
//        return Math.abs(height0(root.left) - height0(root.right)) <= 1 && solution0(root.left) && solution0(root.right);
        return height1(root) >= 0;
    }

    private int height0(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(height0(root.left), height0(root.right)) + 1;
    }

    private int height1(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height1(root.left);
        int rightHeight = height1(root.right);
        if (leftHeight == -1 || rightHeight == -1 || Math.abs(leftHeight - rightHeight) > 1) {
            return -1;
        }

        return Math.max(leftHeight, rightHeight) + 1;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
