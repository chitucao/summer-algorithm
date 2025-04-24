//给定一棵二叉搜索树，请找出其中第 k 大的节点的值。 
//
// 
//
// 示例 1: 
//
// 
//输入: root = [3,1,4,null,2], k = 1
//   3
//  / \
// 1   4
//  \
//   2
//输出: 4 
//
// 示例 2: 
//
// 
//输入: root = [5,3,6,2,4,null,null,1], k = 3
//       5
//      / \
//     3   6
//    / \
//   2   4
//  /
// 1
//输出: 4 
//
// 
//
// 限制： 
//
// 
// 1 ≤ k ≤ 二叉搜索树元素个数 
// 
// Related Topics 树 深度优先搜索 二叉搜索树 二叉树 👍 254 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.List;
import java.util.ArrayList;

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
 * 解法1：倒序中序遍历
 */
class Solution {
    public int kthLargest(TreeNode root, int k) {
        return solution1(root, k);
    }


    int res;
    int k;

    /**
     * 倒序中序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(logn)    这里是递归栈的开销
     * #思路
     * 这里使用倒序中序遍历，从大到小打印二叉树，每次中序的时候k--
     * k==0可以结束了
     * --k==0说明找到该元素，记录该元素
     */
    public int solution1(TreeNode root, int k) {
        this.k = k;
        reverseInOrder(root);
        return res;
    }

    private void reverseInOrder(TreeNode root) {
        if (root == null) {
            return;
        }
        reverseInOrder(root.right);
        if (k == 0) {
            return;
        }
        if (--k == 0) {
            res = root.val;
        }
        reverseInOrder(root.left);
    }

}
//leetcode submit region end(Prohibit modification and deletion)
