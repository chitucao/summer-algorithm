//给定一棵二叉树的根节点 root ，请找出该二叉树中每一层的最大值。 
//
// 
//
// 示例1： 
//
// 
//输入: root = [1,3,2,5,3,null,9]
//输出: [1,3,9]
//解释:
//          1
//         / \
//        3   2
//       / \   \  
//      5   3   9 
// 
//
// 示例2： 
//
// 
//输入: root = [1,2,3]
//输出: [1,3]
//解释:
//          1
//         / \
//        2   3
// 
//
// 示例3： 
//
// 
//输入: root = [1]
//输出: [1]
// 
//
// 示例4： 
//
// 
//输入: root = [1,null,2]
//输出: [1,2]
//解释:      
//           1 
//            \
//             2     
// 
//
// 示例5： 
//
// 
//输入: root = []
//输出: []
// 
//
// 
//
// 提示： 
//
// 
// 二叉树的节点个数的范围是 [0,10⁴] 
// 
// -2³¹ <= Node.val <= 2³¹ - 1 
// 
//
// 
//
// 
// 注意：本题与主站 515 题相同： https://leetcode-cn.com/problems/find-largest-value-in-
//each-tree-row/ 
//
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 52 👎 0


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

/**
 * 解法1：深度优先+先序遍历
 * 解法2：广度优先+队列
 */
class Solution {
    public List<Integer> largestValues(TreeNode root) {
        return solution1(root);
    }

    /**
     * 深度优先+中序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(logn) 递归的栈空间
     */
    public List<Integer> solution1(TreeNode root) {
        List<Integer> res = new ArrayList<Integer>();
        if (root == null) {
            return res;
        }
        dfs(res, root, 0);
        return res;
    }

    public void dfs(List<Integer> res, TreeNode root, int height) {
        if (height == res.size()) {
            res.add(root.val);
        } else {
            // 前序遍历保证后面还是这一层
            res.set(height, Math.max(res.get(height), root.val));
        }

        if (root.left != null) {
            dfs(res, root.left, height + 1);
        }
        if (root.right != null) {
            dfs(res, root.right, height + 1);
        }
    }

    /**
     * 广度优先+队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(n) 队列存储数据的空间，最后一层大概是n/2
     */
    public List<Integer> solution2(TreeNode root) {
        return null;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
