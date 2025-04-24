//给定一个二叉树，找出其最小深度。 
//
// 最小深度是从根节点到最近叶子节点的最短路径上的节点数量。 
//
// 说明：叶子节点是指没有子节点的节点。 
//
// 
//
// 示例 1： 
//
// 
//输入：root = [3,9,20,null,null,15,7]
//输出：2
// 
//
// 示例 2： 
//
// 
//输入：root = [2,null,3,null,4,null,5,null,6]
//输出：5
// 
//
// 
//
// 提示： 
//
// 
// 树中节点数的范围在 [0, 10⁵] 内 
// -1000 <= Node.val <= 1000 
// 
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 672 👎 0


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

import java.util.LinkedList;
import java.util.Queue;

/**
 * 解法1：递归DFS
 * 解法2：队列BFS
 */
class Solution {
    public int minDepth(TreeNode root) {
        return solution0(root);
    }

    /**
     * 深度优先搜索
     * 时间复杂度 O(n)  每个节点访问一次
     * 空间复杂度 O(logn)
     * <p>
     * #思路
     * 1.求根节点的最小深度，先求子节点的最小深度，然后+1
     */
    public int solution1(TreeNode node) {
        if (node == null) {
            return 0;
        }
        if (node.left == null && node.right == null) {
            return 1;
        }

        // 子节点的最小深度
        int minLength = Integer.MAX_VALUE;
        if (node.left != null) {        // 不为空才判断
            minLength = Math.min(minLength, solution1(node.left));
        }
        if (node.right != null) {
            minLength = Math.min(minLength, solution1(node.right));
        }

        // 返回当前最小深度
        return minLength + 1;
    }

    /**
     * 广度优先搜索
     * 时间复杂度 O(n)  每个节点访问一次
     * 空间复杂度 O(n)  队列的大小，队列的大小不会超过树的节点数
     * <p>
     * #思路
     * 1.最先到达叶子节点的深度最小
     */
    class QueueNode {
        TreeNode node;
        int depth;

        public QueueNode(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    public int solution2(TreeNode node) {
        if (node == null) {
            return 0;
        }

        LinkedList<QueueNode> queue = new LinkedList<>();
        queue.offer(new QueueNode(node, 1));
        while (!queue.isEmpty()) {
            QueueNode queueNode = queue.poll();
            TreeNode treeNode = queueNode.node;
            int depth = queueNode.depth;
            // 到达叶子节点
            if (treeNode.left == null && treeNode.right == null) {
                return depth;
            }
            if (treeNode.left != null) {
                queue.offer(new QueueNode(treeNode.left, depth + 1));
            }
            if (treeNode.right != null) {
                queue.offer(new QueueNode(treeNode.right, depth + 1));
            }
        }
        return 0;
    }

    public int solution0(TreeNode root) {
        if (root == null) {
            return 0;
        }
//        if (root.left == null && root.right == null) {
//            return 1;
//        }

//        int minDepth = Integer.MAX_VALUE;
//        if (root.left != null) {
//            minDepth = Math.min(minDepth, solution0(root.left));
//        }
//        if (root.right != null) {
//            minDepth = Math.min(minDepth, solution0(root.right));
//        }
//        return minDepth + 1;

        Queue<QNode> queue = new LinkedList<>();
        queue.add(new QNode(root, 1));
        while (!queue.isEmpty()) {
            QNode qNode = queue.poll();
            TreeNode treeNode = qNode.treeNode;
            int depth = qNode.depth;
            if (treeNode.left == null && treeNode.right == null) {
                return depth;
            }
            if (treeNode.left != null) {
                queue.add(new QNode(treeNode.left, depth + 1));
            }
            if (treeNode.right != null) {
                queue.add(new QNode(treeNode.right, depth + 1));
            }
        }
        return 0;
    }

    class QNode {
        TreeNode treeNode;
        int depth;

        public QNode(TreeNode treeNode, int depth) {
            this.treeNode = treeNode;
            this.depth = depth;
        }
    }


}
//leetcode submit region end(Prohibit modification and deletion)
