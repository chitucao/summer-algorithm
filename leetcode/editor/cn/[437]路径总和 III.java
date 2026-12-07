//给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。 
//
// 路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。 
//
// 
//
// 示例 1： 
//
// 
//
// 
//输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
//输出：3
//解释：和等于 8 的路径有 3 条，如图所示。
// 
//
// 示例 2： 
//
// 
//输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
//输出：3
// 
//
// 
//
// 提示: 
//
// 
// 二叉树的节点个数的范围是 [0,1000] 
// 
// -10⁹ <= Node.val <= 10⁹ 
// -1000 <= targetSum <= 1000 
// 
//
// Related Topics 树 深度优先搜索 二叉树 👍 1401 👎 0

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
 * 解法1：枚举所有节点dsf
 * 解法2：回溯+前缀和 pf
 */
class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        return solution2(root, targetSum);
    }

    /**
    * 双重递归：外层枚举起点，内层从起点往下找
    * 时间复杂度 O(n²)  树退化成链时最坏；平衡树约 O(nlogn)  每个节点都向下枚举所有节点
    * 空间复杂度 O(h)
    */
    public int solution1(TreeNode root, int targetSum) {
        if (root == null) {
            return 0;
        }

        return countFrom(root, targetSum) // 起点是 root
               + solution1(root.left, targetSum) // 起点在左子树里的任意节点
               + solution1(root.right, targetSum);// 起点在右子树里的任意节点
    }

    /** 以 node 为起点往下走，和等于 remain 的路径数 */
    private int countFrom(TreeNode root, long reamin) {
        if (root == null) {
            return 0;
        }
        // 找到了也不能停：后面可能有正负抵消，和再次等于目标
        int cnt = reamin == root.val ? 1 : 0;
        reamin -= root.val;
        return cnt + countFrom(root.left, reamin) + countFrom(root.right, reamin);
    }

    /**
     * 回溯+前缀和
     */
    public int solution2(TreeNode root, int targetSum) {
        Map<Long, Integer> prefixMap = new HashMap();
        prefixMap.put(0L, 1); // 空前缀，路径可以从根节点开始
        return dsf(root, 0L, targetSum, prefixMap);
    }

    // sum表示当前路径的累加，是回溯操作的变量
    private int dsf(TreeNode root, long sum, int targetSum, Map<Long, Integer> prefixMap) {
        if (root == null) {
            return 0;
        }
        sum += root.val;
        int res = prefixMap.getOrDefault(sum - targetSum, 0);   // 先查：以当前节点结尾的路径数
        prefixMap.merge(sum, 1, Integer::sum);                  // 再把自己的前缀和加进去，供子孙使用
        res += dsf(root.left, sum, targetSum, prefixMap);
        res += dsf(root.right, sum, targetSum, prefixMap);
        prefixMap.merge(sum, -1, Integer::sum); // 回溯：离开这个节点，撤销(注意左右孩子要用到这个祖先，所以要左右完事了之后再删除)
        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
