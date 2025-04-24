//输入两棵二叉树A和B，判断B是不是A的子结构。(约定空树不是任意一个树的子结构) 
//
// B是A的子结构， 即 A中有出现和B相同的结构和节点值。 
//
// 例如: 
//给定的树 A: 
//
// 3 
// / \ 
// 4 5 
// / \ 
// 1 2 
//给定的树 B： 
//
// 4 
// / 
// 1 
//返回 true，因为 B 与 A 的一个子树拥有相同的结构和节点值。 
//
// 示例 1： 
//
// 输入：A = [1,2,3], B = [3,1]
//输出：false
// 
//
// 示例 2： 
//
// 输入：A = [3,4,5,1,2], B = [4,1]
//输出：true 
//
// 限制： 
//
// 0 <= 节点个数 <= 10000 
// Related Topics 树 深度优先搜索 二叉树 👍 472 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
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
 * 解法1：深度优先搜索
 */
class Solution {
    public boolean isSubStructure(TreeNode A, TreeNode B) {
        return solution1(A, B);
    }

    /**
     * 深度优先搜索
     * 时间复杂度 O(MN)
     * 空间复杂度 O(M)
     * #思路
     * 1.特殊判断 A或者B都不能为空；
     * 2.当前A包含B或者A左右子树包含B；
     * 3.递归比较A和B左右节点的值，直至B节点为空  可能会碰到A为空或者A.val!=B.val的终止条件
     */
    public boolean solution1(TreeNode A, TreeNode B) {
        return (A != null && B != null) && (recur(A, B) || solution1(A.left, B) || solution1(A.right, B));
    }

    private boolean recur(TreeNode A, TreeNode B) {
        if (B == null) {
            return true;
        }
        if (A == null || A.val != B.val) {
            return false;
        }
        return recur(A.left, B.left) && recur(A.right, B.right);
    }
}
//leetcode submit region end(Prohibit modification and deletion)
