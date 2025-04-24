//给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。判断该树中是否存在 根节点到叶子节点 的路径，这条路径上所有节点值相加等于目标和
// targetSum 。如果存在，返回 true ；否则，返回 false 。 
//
// 叶子节点 是指没有子节点的节点。 
//
// 
//
// 示例 1： 
//
// 
//输入：root = [5,4,8,11,null,13,4,7,2,null,null,null,1], targetSum = 22
//输出：true
//解释：等于目标和的根节点到叶节点路径如上图所示。
// 
//
// 示例 2： 
//
// 
//输入：root = [1,2,3], targetSum = 5
//输出：false
//解释：树中存在两条根节点到叶子节点的路径：
//(1 --> 2): 和为 3
//(1 --> 3): 和为 4
//不存在 sum = 5 的根节点到叶子节点的路径。 
//
// 示例 3： 
//
// 
//输入：root = [], targetSum = 0
//输出：false
//解释：由于树是空的，所以不存在根节点到叶子节点的路径。
// 
//
// 
//
// 提示： 
//
// 
// 树中节点的数目在范围 [0, 5000] 内 
// -1000 <= Node.val <= 1000 
// -1000 <= targetSum <= 1000 
// 
// Related Topics 树 深度优先搜索 二叉树 👍 746 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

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
 * 解法1：递归BFS
 * 解法2：双队列BFS
 */
class Solution {

//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//
//        TreeNode() {
//        }
//
//        TreeNode(int val) {
//            this.val = val;
//        }
//
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        return solution1(root, targetSum);
    }

    /**
     * 递归BFS
     * 时间复杂度O(n)    遍历所有的节点
     * 空间复杂度O(log(n))
     */
    private boolean solution1(TreeNode node, int sum) {
        // 最终没有找到
        if (node == null) {
            return false;
        }
        // 最后一个节点的值等于该值
        if (node.left == null && node.right == null) {
            return node.val == sum;
        }
        return solution1(node.left, sum - node.val) || solution1(node.right, sum - node.val);
    }

    /**
     * 基于队列BFS
     * 时间复杂度O(n)    遍历所有的节点
     * 空间复杂度O(log(n))
     */
    public boolean solution2(TreeNode node, int sum) {

        // 广度优先搜索
        if (node == null) {
            return false;
        }

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<Integer> valQueue = new LinkedList<>();
        nodeQueue.add(node);
        valQueue.add(node.val);

        while (!nodeQueue.isEmpty()) {
            TreeNode cur = nodeQueue.poll();
            Integer temp = valQueue.poll();

            if (cur.left == null && cur.right == null) {
                if (temp == sum) {
                    return true;
                }
                continue;
            }

            if (cur.left != null) {
                nodeQueue.add(cur.left);
                valQueue.add(cur.left.val + temp);
            }
            if (cur.right != null) {
                nodeQueue.add(cur.right);
                valQueue.add(cur.right.val + temp);
            }
        }
        return false;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
