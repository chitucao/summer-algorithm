//给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。
//
// 有效 二叉搜索树定义如下：
//
//
// 节点的左子树只包含 小于 当前节点的数。
// 节点的右子树只包含 大于 当前节点的数。
// 所有左子树和右子树自身必须也是二叉搜索树。
//
//
//
//
// 示例 1：
//
//
//输入：root = [2,1,3]
//输出：true
//
//
// 示例 2：
//
//
//输入：root = [5,1,4,null,null,3,6]
//输出：false
//解释：根节点的值是 5 ，但是右子节点的值是 4 。
//
//
//
//
// 提示：
//
//
// 树中节点数目范围在[1, 10⁴] 内
// -2³¹ <= Node.val <= 2³¹ - 1
//
// Related Topics 树 深度优先搜索 二叉搜索树 二叉树 👍 1346 👎 0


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


import java.util.Stack;

/**
 * 解法1：设计递归函数
 * 解法2：普通递归     存在问题
 * 解法3：中序遍历
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        return solution0(root);
    }

    /**
     * 递归
     * 时间复杂度O(n)
     * 空间复杂度O(n)  空间复杂度取最坏的空间复杂度
     * <p>
     * #思路
     * 设计递归函数，使用父节点的值作为递归函数的low或者high
     * 1.递归调用左子树时，使用node.val作为上界；
     * 2.递归调用右子树时，使用node.val作为下界；
     */
    public boolean solution1(TreeNode node) {
        return solution1(node, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean solution1(TreeNode node, long low, long high) {
        if (node == null) {
            return true;
        }

        if (node.val <= low || node.val >= high) {
            return false;
        }
        return solution1(node.left, low, node.val) && solution1(node.right, node.val, high);
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 判断当前节点时先判断左右节点是否满足；
     */
    public boolean solution2(TreeNode node) {
        if (node == null) {
            return true;
        }

        boolean leftResult = solution1(node.left);
        boolean rightResult = solution1(node.right);
        if (leftResult == false || rightResult == false) {
            return false;
        }
        if (node.left != null && node.left.val >= node.val) {
            return false;
        }
        if (node.right != null && node.right.val <= node.val) {
            return false;
        }
        return true;
    }

    /**
     * 中序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 注意这里需要考虑第一个元素为Integer.MIN_VALUE的情况，所以第一个元素选择Long类型的最小值
     */
    public boolean solution3(TreeNode node) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;
        long inOrder = Long.MIN_VALUE;  // 注意这里的long类型
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            if (cur.val <= inOrder) {
                return false;
            }
            inOrder = cur.val;
            cur = cur.right;
        }
        return true;
    }

    public boolean solution0(TreeNode root) {
        if (root == null) {
            return true;
        }
        return check0(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean check0(TreeNode root, long min, long max) {
        if (root == null) {
            return true;
        }
        if (root.val <= min || root.val >= max) {
            return false;
        }
        return check0(root.left, min, root.val) && check0(root.right, root.val, max);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
