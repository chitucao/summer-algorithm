//给定一个二叉树的根节点 root ，返回它的 中序 遍历。
//
//
//
// 示例 1：
//
//
//输入：root = [1,null,2,3]
//输出：[1,3,2]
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
//输出：[2,1]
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
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
// Related Topics 栈 树 深度优先搜索 二叉树 👍 1105 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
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
 * 解法2：栈 x2
 * 解法3：Morris遍历
 */
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        solution0(root, res);
        return res;
    }

    /**
     * 递归
     * 时间复杂度O(n)
     * 空间复杂度O(n) 这里是程序栈的消耗
     */
    public void solution1(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        solution1(node.left, list);
        list.add(node.val);
        solution1(node.right, list);
    }


    /**
     * 栈（顺序遍历1）
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     *
     * #思路
     * 入栈：记住当前节点，继续向左
     * 出栈：左子树已经完成，访问当前节点，再转向右子树
     *
     * 一次性沿左侧走到底
     */
    private void solution2(TreeNode node, List list) {
        if (node == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;

        // 当前还有节点需要探索，或者栈中还有节点等待访问，就不能结束。
        // 比如说cur到最左边是null，但是栈中有很多元素还需要探索
        while (cur != null || !stack.isEmpty()) {
            // 继续向左探索
            while (cur != null) {
                stack.push(cur);    // 先放入当前元素，再切换到左边元素
                cur = cur.left;
            }

            // 出栈访问，再访问右子树
            cur = stack.pop();
            list.add(cur.val);  // 先弹出当前元素，再切换右边元素
            cur = cur.right;
        }
    }

    /**
     * 栈（顺序遍历2）
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     * <p>
     * 中序遍历和前序遍历有点类似，list.add(cur.val)的位置不同
     * # 思路
     * 多次循环，而不是一次性循环，它把第一种写法的“连续向左走”拆成了多轮外层循环。
     */
    private void solution3(TreeNode node, List list) {
        if (node == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;
        while (cur != null || !stack.isEmpty()) {
            if (cur != null) {
                stack.push(cur);
                cur = cur.left;
            } else {
                cur = stack.pop();
                list.add(cur.val);
                cur = cur.right;
            }
        }
    }

    /**
     * Morris中序遍历
     * 时间复杂度O(n)
     * 空间复杂度O(1)
     */
    // unknown
    private void solution4(TreeNode node, List list) {
        if (node == null) {
            return;
        }

        TreeNode predecessor = null;
        while (node != null) {
            if (node.left != null) {
                // predecessor 节点就是当前 root 节点向左走一步，然后一直向右走至无法走为止
                predecessor = node.left;

                while (predecessor.right != null && predecessor.right != node) {
                    predecessor = predecessor.right;
                }

                // 让 predecessor 的右指针指向 root，继续遍历左子树
                if (predecessor.right == null) {
                    predecessor.right = node;
                    node = node.left;
                }
                // 说明左子树已经访问完了，我们需要断开链接
                else {
                    list.add(node.val);
                    predecessor.right = null;
                    node = node.right;
                }
            } // 如果没有左孩子，则直接访问右孩子
            else {
                list.add(node.val);
                node = node.right;
            }
        }
    }

    public void solution0(TreeNode node, List<Integer> list) {
        if (node == null) {
            return;
        }

        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = node;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            list.add(cur.val);
            cur = cur.right;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
