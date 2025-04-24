//给定两个整数数组 preorder 和 inorder ，其中 preorder 是二叉树的先序遍历， inorder 是同一棵树的中序遍历，请构造二叉树并
//返回其根节点。 
//
// 
//
// 示例 1: 
//
// 
//输入: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
//输出: [3,9,20,null,null,15,7]
// 
//
// 示例 2: 
//
// 
//输入: preorder = [-1], inorder = [-1]
//输出: [-1]
// 
//
// 
//
// 提示: 
//
// 
// 1 <= preorder.length <= 3000 
// inorder.length == preorder.length 
// -3000 <= preorder[i], inorder[i] <= 3000 
// preorder 和 inorder 均 无重复 元素 
// inorder 均出现在 preorder 
// preorder 保证 为二叉树的前序遍历序列 
// inorder 保证 为二叉树的中序遍历序列 
// 
// Related Topics 树 数组 哈希表 分治 二叉树 👍 1490 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Map;
import java.util.HashMap;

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
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return solution1(preorder, inorder);
    }

    /**
     * 递归
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 每次递归拿到根节点和左节点的数量，递归的构建左右子树
     * 1.前序遍历 M LL RR  中序遍历 LL M RR；
     * 2.中序遍历建立元素和对应索引的映射，用于递归建树；
     * 3.拿到根节点，对左右子树分别建树；
     */
    private Map<Integer, Integer> indexMap;

    public TreeNode solution1(int[] preorder, int[] inorder) {
        int n = preorder.length;
        indexMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < n; i++) {
            indexMap.put(inorder[i], i);    // key存值，value存索引
        }
        return recurBuildTree(preorder, inorder, 0, n - 1, 0, n - 1);
    }

    private TreeNode recurBuildTree(int[] preorder, int[] inorder, int preL, int preR, int inL, int inR) {
        // 注意这里是大于等于而不是大于
        if (preL > preR) {
            return null;
        }

        // 拿到前序遍历和中序遍历的根节点索引
        int preRoot = preL;
        int inRoot = indexMap.get(preorder[preRoot]);

        // 建立根节点
        TreeNode root = new TreeNode(preorder[preRoot]);

        // 左子树节点数量（根据中序遍历）
        int leftSize = inRoot - inL;

        // 递归构造左子树
        root.left = recurBuildTree(preorder, inorder, preL + 1, preL + leftSize, inL, inRoot - 1);
        // 递归构造右子树
        root.right = recurBuildTree(preorder, inorder, preL + 1 + leftSize, preR, inRoot + 1, inR);
        return root;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
