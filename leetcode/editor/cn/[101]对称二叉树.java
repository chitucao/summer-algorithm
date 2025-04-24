//给你一个二叉树的根节点 root ， 检查它是否轴对称。
//
//
//
// 示例 1：
//
//
//输入：root = [1,2,2,3,4,4,3]
//输出：true
//
//
// 示例 2：
//
//
//输入：root = [1,2,2,null,3,null,3]
//输出：false
//
//
//
//
// 提示：
//
//
// 树中节点数目在范围 [1, 1000] 内
// -100 <= Node.val <= 100
//
//
//
//
// 进阶：你可以运用递归和迭代两种方法解决这个问题吗？
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 1736 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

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
 * 解法1：递归+左右节点同步移动
 * 解法2：迭代+队列+左右节点同步移动
 */
class Solution {
    public boolean isSymmetric(TreeNode root) {
        return solution0(root);
    }

    /**
     * 递归+左右指针同步移动
     * 时间复杂度 O(n)   遍历了每一个节点
     * 空间复杂度 O(n)   递归的深度
     * #思路
     * 1.检查当前节点是否对称，先检查同步移动的左右两个节点是否对称
     */
    public boolean solution1(TreeNode root) {
        return check(root, root);   // 这里刚开始不做拆分，用了两个root
    }

    private boolean check(TreeNode p, TreeNode q) {
        // 1.都为null x1
        if (p == null && q == null) {
            return true;
        }
        // 2.其中一个为null x2
        if (p == null || q == null) {
            return false;
        }
        // 这里不要忘记当前的步骤，判断两个元素的值是否相等
        // 走到这里说明都不为null x1
        return p.val == q.val && check(p.left, q.right) && check(p.right, q.left);
    }

    /**
     * 迭代+队列+同步移动
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public boolean solution2(TreeNode root) {
        return traverseCheck(root, root);
    }

    private boolean traverseCheck(TreeNode l, TreeNode r) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(l);
        queue.offer(r);
        while (!queue.isEmpty()) {
            TreeNode p = queue.poll();
            TreeNode q = queue.poll();
            if (p == null && q == null) {
                continue;
            }
            if ((p == null || q == null) || p.val != q.val) {
                return false;
            }
            queue.offer(p.left);
            queue.offer(q.right);

            queue.offer(p.right);
            queue.offer(q.left);
        }
        return true;
    }

    public boolean solution0(TreeNode root) {
        return check0(root, root);
    }

    private boolean check0(TreeNode l, TreeNode r) {
        if (l == null && r == null) {
            return true;
        }
        if (l == null || r == null) {
            return false;
        }
        return check0(l.left, r.right) && check0(l.right, r.left) && l.val == r.val;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
