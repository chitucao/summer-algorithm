//给你二叉搜索树的根节点 root ，该树中的 恰好 两个节点的值被错误地交换。请在不改变其结构的情况下，恢复这棵树 。 
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [1,3,null,null,2]
//输出：[3,1,null,null,2]
//解释：3 不能是 1 的左孩子，因为 3 > 1 。交换 1 和 3 使二叉搜索树有效。
// 
//
// 示例 2： 
// 
// 
//输入：root = [3,1,4,null,null,2]
//输出：[2,1,4,null,null,3]
//解释：2 不能在 3 的右子树中，因为 2 < 3 。交换 2 和 3 使二叉搜索树有效。 
//
// 
//
// 提示： 
//
// 
// 树上节点的数目在范围 [2, 1000] 内 
// -2³¹ <= Node.val <= 2³¹ - 1 
// 
//
// 
//
// 进阶：使用 O(n) 空间复杂度的解法很容易实现。你能想出一个只使用 O(1) 空间的解决方案吗？ 
//
// Related Topics 树 深度优先搜索 二叉搜索树 二叉树 👍 811 👎 0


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

import java.util.List;
import java.util.ArrayList;

/**
 * 解法1:显式中序遍历
 */
class Solution {
    public void recoverTree(TreeNode root) {
        solution1(root);
    }

    /**
     * 显式中序遍历
     * 时间复杂度 O(n)   中序遍历一次，寻找元素遍历一次，交换一次
     * 空间复杂度 O(n)   中序遍历数组的大小
     * <p>
     * #思路
     * 1.中序遍历
     * 2.找到错误位置的两个元素
     * 3.dfs执行交换
     */
    public void solution1(TreeNode root) {
        List<Integer> nums = new ArrayList<>();
        inOrder(root, nums);
        int[] swapped = findTwoSwapped(nums);
        recover(root, 2, swapped[0], swapped[1]);
    }

    private void inOrder(TreeNode root, List<Integer> nums) {
        if (root == null) {
            return;
        }
        inOrder(root.left, nums);
        nums.add(root.val);
        inOrder(root.right, nums);
    }

    private int[] findTwoSwapped(List<Integer> nums) {
        int n = nums.size();
        int x = -1;
        int y = -1;

        for (int i = 0; i < n - 1; i++) {
            if (nums.get(i) > nums.get(i + 1)) {
                y = i + 1;
                if (x == -1) {
                    x = i;
                } else {
                    break;
                }
            }
        }
        return new int[]{nums.get(x), nums.get(y)};
    }

    private void recover(TreeNode root, int count, int x, int y) {
        if (root == null || count == 0) {
            return;
        }

        if (root.val == x || root.val == y) {
            root.val = root.val == x ? y : x;
            count--;
        }
        recover(root.left, count, x, y);
        recover(root.right, count, x, y);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
