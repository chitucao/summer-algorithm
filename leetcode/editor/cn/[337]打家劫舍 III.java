//小偷又发现了一个新的可行窃的地区。这个地区只有一个入口，我们称之为
// root 。
//
// 除了
// root 之外，每栋房子有且只有一个“父“房子与之相连。一番侦察之后，聪明的小偷意识到“这个地方的所有房屋的排列类似于一棵二叉树”。 如果 两个直接相连的
//房子在同一天晚上被打劫 ，房屋将自动报警。
//
// 给定二叉树的 root 。返回 在不触动警报的情况下 ，小偷能够盗取的最高金额 。
//
//
//
// 示例 1:
//
//
//
//
//输入: root = [3,2,3,null,3,null,1]
//输出: 7
//解释: 小偷一晚能够盗取的最高金额 3 + 3 + 1 = 7
//
// 示例 2:
//
//
//
//
//输入: root = [3,4,5,1,3,null,1]
//输出: 9
//解释: 小偷一晚能够盗取的最高金额 4 + 5 = 9
//
//
//
//
// 提示：
//
//
//
//
//
// 树的节点数在 [1, 10⁴] 范围内
// 0 <= Node.val <= 10⁴
//
//
// Related Topics 树 深度优先搜索 动态规划 二叉树 👍 1518 👎 0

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

import java.util.HashMap;
import java.util.Map;

/**
 * 解法1：动态规划+dfs+哈希
 * 解法2：动态规划+dfs+数组记录
 */
class Solution {
    public int rob(TreeNode root) {
        return solution2(root);
    }

    /**
     * 动态规划+dfs+哈希记忆
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 转移方程
     * 1.选择root，则不能选择子节点dp[root][0] = dp[root.left][1] + dp[root.right][1]
     * 2.不选择root，可以选择max(left[0]or[1]) + right[0]or[1]
     */
    Map<TreeNode, Integer> selected    = new HashMap<>();
    Map<TreeNode, Integer> notSelected = new HashMap<>();

    public int solution1(TreeNode root) {
        dfs(root);
        return Math.max(selected.getOrDefault(root, 0), notSelected.getOrDefault(root, 1));
    }

    private void dfs(TreeNode node) {
        if (node == null) {
            return;
        }

        dfs(node.left);
        dfs(node.right);

        selected.put(node, node.val + notSelected.getOrDefault(node.left, 0) + notSelected.getOrDefault(node.right, 0));
        notSelected.put(node, Math.max(selected.getOrDefault(node.left, 0), notSelected.getOrDefault(node.left, 0))
                              + Math.max(selected.getOrDefault(node.right, 0), notSelected.getOrDefault(node.right, 0)));
    }

    /**
     * 动态规划+dfs+结果传递
     * 时间复杂度 O(n)  栈空间的复杂度
     * 空间复杂度 O(n)
     * #思路
     * 使用空间为2的数组记录选择当前节点和不选择当前节点的情况，每个root只和left、right有关
     */
    public int solution2(TreeNode root) {
        int[] arr = dfs1(root);
        return Math.max(arr[0], arr[1]);
    }

    private int[] dfs1(TreeNode node) {
        if (node == null) {
            return new int[] { 0, 0 };
        }
        int[] l = dfs1(node.left);
        int[] r = dfs1(node.right);
        int selected = node.val + l[1] + r[1];
        int notSelected = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);
        return new int[] { selected, notSelected };
    }

}
//leetcode submit region end(Prohibit modification and deletion)
