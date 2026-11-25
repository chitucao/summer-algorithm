//二叉树中，如果一个节点是其父节点的唯一子节点，则称这样的节点为 “独生节点” 。二叉树的根节点不会是独生节点，因为它没有父节点。 
//
// 给定一棵二叉树的根节点 root ，返回树中 所有的独生节点的值所构成的数组 。数组的顺序 不限 。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：root = [1,2,3,null,4]
//输出：[4]
//解释：浅蓝色的节点是唯一的独生节点。
//节点 1 是根节点，不是独生的。
//节点 2 和 3 有共同的父节点，所以它们都不是独生的。
// 
//
// 示例 2： 
//
// 
//
// 
//输入：root = [7,1,4,6,null,5,3,null,null,null,null,null,2]
//输出：[6,2]
//输出：浅蓝色的节点是独生节点。
//请谨记，顺序是不限的。 [2,6] 也是一种可接受的答案。
// 
//
// 示例 3： 
//
// 
//
// 
//输入：root = [11,99,88,77,null,null,66,55,null,null,44,33,null,null,22]
//输出：[77,55,33,66,44,22]
//解释：节点 99 和 88 有共同的父节点，节点 11 是根节点。
//其他所有节点都是独生节点。
// 
//
// 
//
// 提示： 
//
// 
// tree 中节点个数的取值范围是 [1, 1000]。 
// 1 <= Node.val <= 10⁶ 
// 
//
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 34 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/**
 * 解法1：dfs
 * 解法2：bfs
 */

class Solution {
    public List<Integer> getLonelyNodes(TreeNode root) {
        return solution1(root);
    }

    public List<Integer> solution1(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        dfs(root, res);
        return res;
    }

    /**
     * dfs
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    private void dfs(TreeNode root, List<Integer> res) {
        if (root == null) {
            return;
        }

        if (root.left != null) {
            dfs(root.left, res);
            if (root.right == null) {
                res.add(root.left.val);
            }
        }

        if (root.right != null) {
            dfs(root.right, res);
            if (root.left == null) {
                res.add(root.right.val);
            }
        }
    }

    /**
    * bfs
    * 时间复杂度 O(n)
    * 空间复杂度 O(n)
    */
    private void bfs(TreeNode root, List<Integer> res) {
        if (root == null) {
            return;
        }
        Queue<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            if (node.left != null) {
                queue.offer(node.left);
                if (node.right == null) {
                    res.add(node.left.val);
                }
            }

            if (node.right != null) {
                queue.offer(node.right);
                if (node.left == null) {
                    res.add(node.right.val);
                }
            }

        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
