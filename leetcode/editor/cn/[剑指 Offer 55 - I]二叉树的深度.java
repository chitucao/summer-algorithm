//输入一棵二叉树的根节点，求该树的深度。从根节点到叶节点依次经过的节点（含根、叶节点）形成树的一条路径，最长路径的长度为树的深度。 
//
// 例如： 
//
// 给定二叉树 [3,9,20,null,null,15,7]， 
//
//     3
//   / \
//  9  20
//    /  \
//   15   7 
//
// 返回它的最大深度 3 。 
//
// 
//
// 提示： 
//
// 
// 节点总数 <= 10000 
// 
//
// 注意：本题与主站 104 题相同：https://leetcode-cn.com/problems/maximum-depth-of-binary-
//tree/ 
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 167 👎 0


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

import java.util.LinkedList;
import java.util.TreeMap;

/**
 * 解法1：DFS
 * 解法2：BFS
 */
class Solution {
    public int maxDepth(TreeNode root) {
        return solution2(root);
    }

    /**
     * DFS
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution1(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return Math.max(solution1(root.left), solution1(root.right)) + 1;
    }

    /**
     * BFS
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public int solution2(TreeNode root) {
        if (root == null) {
            return 0;
        }
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        LinkedList<TreeNode> temp;

        int res = 0;
        while (!queue.isEmpty()) {
            temp = new LinkedList<>();
            for (TreeNode node : queue) {
                if (node.left != null) {
                    temp.add(node.left);
                }
                if (node.right != null) {
                    temp.add(node.right);
                }
            }
            queue = temp;
            res++;
        }
        return res;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
