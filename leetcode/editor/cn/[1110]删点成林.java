//给出二叉树的根节点 root，树上每个节点都有一个不同的值。
//
// 如果节点值在 to_delete 中出现，我们就把该节点从树上删去，最后得到一个森林（一些不相交的树构成的集合）。
//
// 返回森林中的每棵树。你可以按任意顺序组织答案。
//
//
//
// 示例 1：
//
//
//
//
//输入：root = [1,2,3,4,5,6,7], to_delete = [3,5]
//输出：[[1,2,null,4],[6],[7]]
//
//
// 示例 2：
//
//
//输入：root = [1,2,4,null,3], to_delete = [3]
//输出：[[1,2,4]]
//
//
//
//
// 提示：
//
//
// 树中的节点数最大为 1000。
// 每个节点都有一个介于 1 到 1000 之间的值，且各不相同。
// to_delete.length <= 1000
// to_delete 包含一些从 1 到 1000、各不相同的值。
//
//
// Related Topics 树 深度优先搜索 数组 哈希表 二叉树 👍 275 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
class Solution {
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        return dfs(root,to_delete);
    }

    /**
     * 解法1：dfs
     * 时间复杂度 O(n) 需遍历所有的节点
     * 空间复杂度 O(n) 栈的深度，直到叶子节点
     */
    public List<TreeNode> dfs(TreeNode root, int[] to_delete) {
        Set<Integer> toDeleteSet = new HashSet<>();
        for (int val : to_delete) {
            toDeleteSet.add(val);
        }
        List<TreeNode> list = new ArrayList<>();
        dfs(root, true, toDeleteSet, list);
        return list;
    }

    private TreeNode dfs(TreeNode root, boolean isRoot, Set<Integer> toDeleteSet, List<TreeNode> list) {
        if (root == null) {
            return null;
        }
        boolean deleted = toDeleteSet.contains(root.val);
        root.left = dfs(root.left, deleted, toDeleteSet, list);
        root.right = dfs(root.right, deleted, toDeleteSet, list);
        if (deleted) {
            return null;
        } else {
            if (isRoot) {
                list.add(root);
            }
            return root;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
