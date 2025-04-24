//给定一个二叉树，返回它的 后序 遍历。
//
// 示例:
//
// 输入: [1,null,2,3]
//   1
//    \
//     2
//    /
//   3
//
//输出: [3,2,1]
//
// 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
// Related Topics 栈 树 深度优先搜索 二叉树 👍 685 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;
import java.util.Stack;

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
 * 解法2：栈
 * 解法3：Morris遍历
 */
class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        solution0(root, res);
        return res;
    }

    /**
     * 递归
     * 时间复杂度O(n)
     * 空间复杂度O(n) 这里是程序栈的开销
     */
    public void solution1(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        solution1(node.left, list);
        solution1(node.right, list);
        list.add(node.val);
    }

    /**
     * 栈（模拟递归的过程）
     * 时间复杂度O(n)
     * 空间复杂度O(n)
     */
    public void solution2(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        Stack<TreeNode> stack = new Stack<>();
        TreeNode prev = null;
        while (node != null || !stack.isEmpty()) {
            // 有左边节点先添加左边节点
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            // 没有右边节点或者右边节点上一步已经加入，加入当前节点
            if (node.right == null || node.right == prev) {
                list.add(node.val);
                prev = node;
                // 注意这里设置为null方便下一步继续弹出节点
                node = null;
            } else {
                // 有右边节点，需要将当前节点再次入栈
                stack.push(node);
                node = node.right;
            }
        }
    }

    /**
     * Morris后序遍历
     * 时间复杂度O(n)
     * 空间复杂度O(1)
     */
    // unknown
    public void solution3(TreeNode node, List list) {
        if (node == null) {
            return;
        }
        TreeNode p1 = node;
        TreeNode p2 = null;

        while (p1 != null) {
            p2 = p1.left;
            if (p2 != null) {
                while (p2.right != null && p2.right != p1) {
                    p2 = p2.right;
                }
                if (p2.right == null) {
                    p2.right = p1;
                    p1 = p1.left;
                    continue;
                } else {
                    p2.right = null;
                    addPath(list, p1.left);
                }
            }
            p1 = p1.right;
        }
        addPath(list, node);
    }

    private void addPath(List<Integer> list, TreeNode node) {
        int count = 0;
        while (node != null) {
            ++count;
            list.add(node.val);
            node = node.right;
        }
        int left = list.size() - count, right = list.size() - 1;
        while (left < right) {
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }
    }

    public void solution0(TreeNode root, List<Integer> res) {
        if(root == null){
            return;
        }
       solution0(root.left,res);
       solution0(root.right,res);
       res.add(root.val);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
