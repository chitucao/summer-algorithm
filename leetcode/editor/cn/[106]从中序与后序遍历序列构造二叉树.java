//给定两个整数数组 inorder 和 postorder ，其中 inorder 是二叉树的中序遍历， postorder 是同一棵树的后序遍历，请你构造并
//返回这颗 二叉树 。 
//
// 
//
// 示例 1: 
// 
// 
//输入：inorder = [9,3,15,20,7], postorder = [9,15,7,20,3]
//输出：[3,9,20,null,null,15,7]
// 
//
// 示例 2: 
//
// 
//输入：inorder = [-1], postorder = [-1]
//输出：[-1]
// 
//
// 
//
// 提示: 
//
// 
// 1 <= inorder.length <= 3000 
// postorder.length == inorder.length 
// -3000 <= inorder[i], postorder[i] <= 3000 
// inorder 和 postorder 都由 不同 的值组成 
// postorder 中每一个值都在 inorder 中 
// inorder 保证是树的中序遍历 
// postorder 保证是树的后序遍历 
// 
//
// Related Topics 树 数组 哈希表 分治 二叉树 👍 1417 👎 0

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
class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        return solution1(inorder, postorder);
    }

    private Map<Integer, Integer> inOrderMap;

    /**
    * 递归
    * 时间复杂度 O(n)
    * 空间复杂度 O(n)
    * #思路
    * 每次递归拿到根节点和左节点的数量，递归的构建左右子树
    * 1.后序遍历 LL RR M  中序遍历 LL M RR；
    * 2.中序遍历建立元素和对应索引的映射，用于递归建树；
    * 3.拿到根节点，对左右子树分别建树；
     *
     * 1. 后序遍历最后一个节点是根节点。
     * 2. 在中序遍历中找到根节点位置。
     * 3. 根节点左侧是左子树，右侧是右子树。
     * 4. 根据左右子树节点数量，划分后序遍历区间。
     * 5. 递归构造左右子树。
    */
    public TreeNode solution1(int[] inorder, int[] postorder) {
        int n = inorder.length;
        inOrderMap = new HashMap<Integer, Integer>();
        for (int i = 0; i < n; i++) {
            inOrderMap.put(inorder[i], i);
        }
        return recurBuildTree(inorder, postorder, 0, n - 1, 0, n - 1);
    }

    private TreeNode recurBuildTree(int[] inorder, int[] postorder, int inL, int inR, int postL, int postR) {
        if (postL > postR) {
            return null;
        }

        int postRoot = postR;
        int inRoot = inOrderMap.get(postorder[postRoot]);

        TreeNode root = new TreeNode(postorder[postRoot]);
        int leftSize = inRoot - inL;
        root.left = recurBuildTree(inorder, postorder, inL, inRoot - 1, postL, postL + leftSize - 1);
        root.right = recurBuildTree(inorder, postorder, inRoot + 1, inR, postL + leftSize, postR - 1);

        return root;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
