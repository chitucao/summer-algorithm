//给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
//
//
//
// 示例 1：
//
//
//输入：root = [1,null,2,3]
//输出：[1,2,3]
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
//输入：root = [1]
//输出：[1]
//
//
// 示例 4：
//
//
//输入：root = [1,2]
//输出：[1,2]
//
//
// 示例 5：
//
//
//输入：root = [1,null,2]
//输出：[1,2]
//
//
//
//
// 提示：
//
//
// 树中节点数目在范围 [0, 100] 内
// -100 <= Node.val <= 100
//
//
//
//
// 进阶：递归算法很简单，你可以通过迭代算法完成吗？
// Related Topics 栈 树 深度优先搜索 二叉树 👍 644 👎 0


//leetcode submit region begin(Prohibit modification and deletion)


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.TreeMap;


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
 * 解法2：栈 x3
 * 解法3：Morris遍历
 */
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        solution0(root, res);
        return res;
    }

    /**
     * 递归
     * 时间复杂度O(n)
     * 空间复杂度O(n) 这里是递归栈的开销
     */
    public void solution1(TreeNode node, List<Integer> list) {
        if (node == null) {
            return;
        }
        list.add(node.val);
        solution1(node.left, list);
        solution1(node.right, list);
    }

    /**
     * 栈
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     * #思路
     * 1.首先弹出父节点，然后依次加入右节点、左节点；
     */
    public void solution2(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<TreeNode>();
        stack.push(node);

        while (!stack.isEmpty()) {
            TreeNode pop = stack.pop();
            list.add(pop.val);
            // 注意是先放右边的，后放左边的
            if (pop.right != null) {
                stack.push(pop.right);
            }
            if (pop.left != null) {
                stack.push(pop.left);
            }
        }
    }

    /**
     * 栈（顺序遍历1）
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     */
    public void solution3(TreeNode node, List list) {
        if (node == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<TreeNode>();
        TreeNode cur = node;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {       // 优先处理left
                list.add(cur.val);
                stack.push(cur);
                cur = cur.left;
            }

            cur = stack.pop();
            cur = cur.right;
        }
    }

    /**
     * 栈（顺序遍历2）
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     */
    public void solution4(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;
        while (cur != null || !stack.isEmpty()) {
            if (cur != null) {
                // 直接加入当前节点的值
                list.add(cur.val);
                // 加入当前节点后再判断加入左边节点
                stack.push(cur);
                cur = cur.left;
            } else {
                // 左边节点为空时，弹出，处理右边节点
                cur = stack.pop();
                cur = cur.right;
            }
        }
    }

//    /**
//     * Morris前序遍历
//     * 时间复杂度O(n)
//     * 空间复杂度O(1)
//     */
//    // unknown
//    public void solution5(TreeNode node, List list) {
//        if (node == null) {
//            return;
//        }
//        // 临时节点
//        TreeNode p1 = node;
//        TreeNode p2 = null;
//        while (p1 != null) {
//            // 当前节点的左节点
//            p2 = p1.left;
//            if (p2 != null) {
//                // 如果当前节点的左子节点不为空，在当前节点的左子树中找到当前节点在中序遍历下的前驱节点
//                while (p2.right != null && p2.right != p1) {
//                    p2 = p2.right;
//                }
//                // 如果前驱节点的右子节点为空，将当前节点加入答案，并将前驱节点的右子节点更新为当前节点，
//                // 当前节点更新为当前节点的左子节点。
//                if (p2.right == null) {
//                    list.add(p1.val);
//                    p2.right = p1;
//                    p1 = p1.left;
//                    continue;
//                } else {
//                    // 如果前驱节点的右子节点为当前节点，将它的右子节点重新设为空
//                    p2.right == null;
//                }
//            } else {
//                // 如果当前节点的左子节点为空，将当前节点加入答案
//                list.add(p1.val);
//            }
//            // 当前节点更新为当前节点的右子节点
//            p1 = p1.right;
//        }
//    }
    public void solution0(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                list.add(cur.val);
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            cur = cur.right;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
