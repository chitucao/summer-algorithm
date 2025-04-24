//输入某二叉树的前序遍历和中序遍历的结果，请构建该二叉树并返回其根节点。
//
// 假设输入的前序遍历和中序遍历的结果中都不含重复的数字。
//
//
//
// 示例 1:
//
//
//Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
//Output: [3,9,20,null,null,15,7]
//
//
// 示例 2:
//
//
//Input: preorder = [-1], inorder = [-1]
//Output: [-1]
//
//
//
//
// 限制：
//
// 0 <= 节点个数 <= 5000
//
//
//
// 注意：本题与主站 105 题重复：https://leetcode-cn.com/problems/construct-binary-tree-from-
//preorder-and-inorder-traversal/
// Related Topics 树 数组 哈希表 分治 二叉树 👍 671 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Map;
import java.util.HashMap;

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
 * 解法1：递归
 * <p>
 * #Extend
 * 输出二叉树的右视图  https://www.nowcoder.com/practice/c9480213597e45f4807880c763ddd5f0
 * solution2
 */
class Solution {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return solution0(preorder, inorder);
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
    private Map<Integer, Integer> indexMap = new HashMap<>();     // 中序遍历 value <> idx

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
        int leftSize = inRoot - inL;    // 注意这里是完整的左边大小

        // 递归构造左子树
        root.left = recurBuildTree(preorder, inorder, preL + 1, preL + leftSize, inL, inRoot - 1);
        // 递归构造右子树
        root.right = recurBuildTree(preorder, inorder, preL + 1 + leftSize, preR, inRoot + 1, inR);
        return root;
    }

    /**
     * 输出二叉树的右视图  https://www.nowcoder.com/practice/c9480213597e45f4807880c763ddd5f0
     * #思路
     * 1.通常可以先建立二叉树，然后找到右视图；
     * 2.这里是递归的过程中简历右视图；
     */
    private int preRoot = 0;
    private HashMap<Integer, Integer> ansMap = new HashMap<>();
    private HashMap<Integer, Integer> inOrderMap = new HashMap<>();

    private int[] solution2(int[] preOrder, int[] inOrder) {
        int n = inOrder.length;
        for (int i = 0; i < n; i++) {
            inOrderMap.put(inOrder[i], i);
        }
        reBuildTree(preOrder, inOrder, 0, n - 1, 0);
        int[] res = new int[ansMap.size()];
        for (int i = 0; i < ansMap.size(); i++) {
            res[i] = ansMap.get(i);
        }
        return res;
    }

    private void reBuildTree(int[] preOrder, int[] inOrder, int inL, int inR, int depth) {
        if (inL > inR) {
            return;
        }
        int inRoot = inOrderMap.get(preOrder[preRoot++]);
        reBuildTree(preOrder, inOrder, inL, inRoot - 1, depth + 1);
        reBuildTree(preOrder, inOrder, inRoot + 1, inR, depth + 1);
        ansMap.put(depth, inOrder[inRoot]);
    }

    public TreeNode solution0(int[] preorder, int[] inorder) {
        return buildTree0(preorder, inorder);
    }

    private TreeNode buildTree0(int[] preorder, int[] inorder) {
        int n = preorder.length;
        for (int i = 0; i < n; i++) {
            indexMap.put(inorder[i], i);
        }
        return rebuildTree(preorder, inorder, 0, n - 1, 0, n - 1);
    }

    private TreeNode rebuildTree(int[] preorder, int[] inorder, int preL, int preR, int inL, int inR) {
        if (preL > preR) {
            return null;
        }

        int inRoot = indexMap.get(preorder[preL]);
        int leftSize = inRoot - inL;

        TreeNode root = new TreeNode(preorder[preL]);
        root.left = recurBuildTree(preorder, inorder, preL + 1, preL + leftSize, inL, inRoot - 1);
        root.right = recurBuildTree(preorder, inorder, preL + leftSize + 1, preR, inRoot + 1, inR);
        return root;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
