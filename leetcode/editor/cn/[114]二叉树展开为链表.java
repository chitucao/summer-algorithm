//给你二叉树的根结点 root ，请你将它展开为一个单链表： 
//
// 
// 展开后的单链表应该同样使用 TreeNode ，其中 right 子指针指向链表中下一个结点，而左子指针始终为 null 。 
// 展开后的单链表应该与二叉树 先序遍历 顺序相同。 
// 
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [1,2,5,3,4,null,6]
//输出：[1,null,2,null,3,null,4,null,5,null,6]
// 
//
// 示例 2： 
//
// 
//输入：root = []
//输出：[]
// 
//
// 示例 3： 
//
// 
//输入：root = [0]
//输出：[0]
// 
//
// 
//
// 提示： 
//
// 
// 树中结点数在范围 [0, 2000] 内 
// -100 <= Node.val <= 100 
// 
//
// 
//
// 进阶：你可以使用原地算法（O(1) 额外空间）展开这棵树吗？ 
//
// Related Topics 栈 树 深度优先搜索 链表 二叉树 👍 1281 👎 0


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

import java.util.List;
import java.util.ArrayList;
import java.util.Stack;

/**
 * 解法1：前序遍历+列表
 * 解法2：栈前序遍历和展开同步进行
 * 解法3：寻找前驱节点
 */
class Solution {
    public void flatten(TreeNode root) {
        solution2(root);
    }

    /**
     * 前序遍历+列表
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public void solution1(TreeNode root) {
        List<TreeNode> list = new ArrayList<>();
        preOrder(root, list);
        for (int i = 1; i < list.size(); i++) {
            TreeNode pre = list.get(i - 1);
            TreeNode cur = list.get(i);
            pre.left = null;
            pre.right = cur;
        }
    }

    private void preOrder(TreeNode root, List<TreeNode> list) {
        if (root == null) {
            return;
        }
        list.add(root);
        preOrder(root.left, list);
        preOrder(root.right, list);
    }

    /**
     * 栈前序遍历+展开同步进行
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public void solution2(TreeNode root) {
        if (root == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        TreeNode prev = null;

        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            if (prev != null) {
                prev.left = null;
                prev.right = cur;
            }

            if (cur.right != null) {
                stack.push(cur.right);
            }

            if (cur.left != null) {
                stack.push(cur.left);
            }

            prev = cur;
        }
    }


    /**
     * 寻找前驱节点
     * 时间复杂度 O(n)  每个节点访问一次，寻找前驱节点最多访问一次
     * 空间复杂度 O(1)
     * #思路
     * 1.前驱遍历 根、左、右
     * 2.如果根的左节点不为空，则左节点中最右边的那个节点访问后（根的前驱），才会访问根的右节点
     * 3.找到根的前驱节点，然后连接根的右节点，同时根节点变成根节点的右节点；
     */
    public void solution3(TreeNode root) {
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left != null) {
                TreeNode next = cur.left;    // cur下一个访问

                TreeNode pre = cur.left;  // cur的前驱节点
                while (pre.right != null) {
                    pre = pre.right;
                }

                pre.right = cur.right;   // 前驱节点的下一个节点是cur右节点

                // cur的左右连接
                cur.left = null;
                cur.right = next;
            }
            cur = cur.right;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
