//给你一个二叉树的根节点 root ，按 任意顺序 ，返回所有从根节点到叶子节点的路径。 
//
// 叶子节点 是指没有子节点的节点。 
//
// 示例 1： 
// 
// 
//输入：root = [1,2,3,null,5]
//输出：["1->2->5","1->3"]
// 
//
// 示例 2： 
//
// 
//输入：root = [1]
//输出：["1"]
// 
//
// 
//
// 提示： 
//
// 
// 树中节点的数目在范围 [1, 100] 内 
// -100 <= Node.val <= 100 
// 
//
// Related Topics 树 深度优先搜索 字符串 回溯 二叉树 👍 944 👎 0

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
import java.util.List;
import java.util.Queue;

/**
 * 解法1：dfs PF
 * 解法2：bfs
 */
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        return solution1(root);
    }

    /**
     * dfs
     * 时间复杂度    O(n^2) 顶点数 * 顶点上的字符串复制
     * 空间复杂度    O(n^2) 顶点数 * 顶点上的字符串复制
     */
    public List<String> solution1(TreeNode root) {
        List<String> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        dfs(root, "", res);
        return res;
    }

    private void dfs(TreeNode root, String path, List<String> res) {
        if (root == null) {
            return;
        }
        StringBuilder sb = new StringBuilder(path);
        sb.append(root.val);
        if (root.left == null && root.right == null) {
            res.add(sb.toString());
            return;
        } else {
            sb.append("->");
            dfs(root.left, sb.toString(), res);
            dfs(root.right, sb.toString(), res);
        }
    }

    /**
    * bfs
    * 时间复杂度    O(n^2)  顶点数 * 顶点上的字符串复制
    * 空间复杂度    O(n^2)  顶点数 * 顶点上的字符串复制
    */
    public List<String> solution2(TreeNode root) {
        List<String> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<String> pathQueue = new LinkedList<>();
        nodeQueue.add(root);
        pathQueue.add(String.valueOf(root.val));
        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.poll();
            String path = pathQueue.poll();
            if (node.left == null && node.right == null) {
                res.add(path);
            } else {
                if (node.left != null) {
                    nodeQueue.add(node.left);
                    pathQueue.add(new StringBuilder(path).append("->").append(node.left.val).toString());
                }
                if (node.right != null) {
                    nodeQueue.add(node.right);
                    pathQueue.add(new StringBuilder(path).append("->").append(node.right.val).toString());
                }
            }
        }
        return res;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
