//给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 高度平衡 二叉搜索树。 
//
// 高度平衡 二叉树是一棵满足「每个节点的左右两个子树的高度差的绝对值不超过 1 」的二叉树。 
//
// 
//
// 示例 1： 
// 
// 
//输入：nums = [-10,-3,0,5,9]
//输出：[0,-3,9,-10,null,5]
//解释：[0,-10,5,null,-3,null,9] 也将被视为正确答案：
//
// 
//
// 示例 2： 
// 
// 
//输入：nums = [1,3]
//输出：[3,1]
//解释：[1,null,3] 和 [3,1] 都是高度平衡二叉搜索树。
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 10⁴ 
// -10⁴ <= nums[i] <= 10⁴ 
// nums 按 严格递增 顺序排列 
// 
//
// Related Topics 树 二叉搜索树 数组 分治 二叉树 👍 1196 👎 0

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

import java.util.Random;

/**
 * 解法1：分治：取中点为根，递归构建左右子树
 */
class Solution {
    public TreeNode sortedArrayToBST(int[] nums) {
        return solution0(nums);
    }

    /**
     * 分治：取中点为根，递归构建左右子树
     * 时间复杂度 O(n)     每个元素建一个节点
     * 空间复杂度 O(logn)  递归深度等于树高
     * #思路
     * 为了使尽量平衡，可以取（奇数）中间节点或者（偶数）中间节点左/右边的元素为根节点构建，递归构建
     */
    public TreeNode solution1(int[] nums) {
        return dfs(nums, 0, nums.length - 1);
    }

    Random random = new Random();

    private TreeNode dfs(int[] nums, int l, int r) {
        if (l > r) {
            return null;
        }

        int mid = (l + r) / 2; // 左边
        //        int mid = (l + r + 1) / 2;  // 右边
        //        int mid = (l + r + random.nextInt(2));  // 随机左右
        TreeNode root = new TreeNode(nums[mid]);
        root.left = dfs(nums, l, mid - 1);
        root.right = dfs(nums, mid + 1, r);
        return root;
    }

    public TreeNode solution0(int[] nums) {
        return dfs0(nums, 0, nums.length - 1);
    }

    public TreeNode dfs0(int[] nums, int l, int r) {
        if (l > r) {
            return null;
        }
        int mid = l + (r - l) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        root.left = dfs0(nums, l, mid - 1);
        root.right = dfs0(nums, mid + 1, r);
        return root;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
