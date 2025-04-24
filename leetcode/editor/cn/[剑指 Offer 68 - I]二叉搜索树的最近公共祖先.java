//给定一个二叉搜索树, 找到该树中两个指定节点的最近公共祖先。 
//
// 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个结点 p、q，最近公共祖先表示为一个结点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（
//一个节点也可以是它自己的祖先）。” 
//
// 例如，给定如下二叉搜索树: root = [6,2,8,0,4,7,9,null,null,3,5] 
//
// 
//
// 
//
// 示例 1: 
//
// 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 8
//输出: 6 
//解释: 节点 2 和节点 8 的最近公共祖先是 6。
// 
//
// 示例 2: 
//
// 输入: root = [6,2,8,0,4,7,9,null,null,3,5], p = 2, q = 4
//输出: 2
//解释: 节点 2 和节点 4 的最近公共祖先是 2, 因为根据定义最近公共祖先节点可以为节点本身。 
//
// 
//
// 说明: 
//
// 
// 所有节点的值都是唯一的。 
// p、q 为不同节点且均存在于给定的二叉搜索树中。 
// 
//
// 注意：本题与主站 235 题相同：https://leetcode-cn.com/problems/lowest-common-ancestor-of-
//a-binary-search-tree/ 
// Related Topics 树 深度优先搜索 二叉搜索树 二叉树 👍 206 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

//import top.dennyfly.datastructure.L06_Binary_Search_Tree.TreeNode;

import java.util.ArrayList;
import java.util.List;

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
 * 解法1：两次遍历
 * 解法2：一次遍历
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return solution0(root, p, q);
    }

    /**
     * 两次遍历
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 1.从根节点出发，分别找到到p和q的路径path；
     * 2.同步遍历两条路径，如果在某个节点上两个path的元素相同，那么说明有祖先节点，继续向下；
     * 3.直至遍历到最后，最后那个是最近的公共祖先；
     */
    public TreeNode solution1(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> pathp = getPath(root, p);
        List<TreeNode> pathq = getPath(root, q);
        TreeNode ans = null;
        for (int i = 0; i < pathp.size() && i < pathq.size(); i++) {
            if (pathp.get(i) == pathq.get(i)) {
                ans = pathp.get(i);
            } else {
                break;  // 注意直到分叉前一直是相等的
            }
        }
        return ans;
    }

    private List<TreeNode> getPath(TreeNode root, TreeNode target) {
        List<TreeNode> path = new ArrayList<>();
        TreeNode node = root;
        while (node != target) {
            path.add(node);
            if (target.val < node.val) {
                node = node.left;
            } else {
                node = node.right;
            }
        }
        path.add(node);
        return path;
    }

    /**
     * 两次遍历
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(1)
     * #思路
     * 1.从root节点向下遍历，判断p和q对应root的位置，同一侧则继续向下，直到出现分叉在不同侧，跳出循环；
     */
    public TreeNode solution2(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode ans = root;
        while (true) {
            if (p.val < ans.val && q.val < ans.val) {
                ans = ans.left;
            } else if (p.val > ans.val && q.val > ans.val) {
                ans = ans.right;
            } else {
                break;
            }
        }
        return ans;
    }

    public TreeNode solution0(TreeNode root, TreeNode p, TreeNode q) {
//        ArrayList<TreeNode> pathp = getPath0(root, p);
//        ArrayList<TreeNode> pathq = getPath0(root, q);
//
//        TreeNode ans = root;
//        for (int i = 0; i < pathp.size() && i < pathq.size(); i++) {
//            if (pathp.get(i) == pathq.get(i)) {
//                ans = pathp.get(i);
//            } else {
//                break;
//            }
//        }
//        return ans;

        TreeNode ans = root;
        while (true) {
            if (p.val < ans.val && q.val < ans.val) {
                ans = ans.left;
            } else if (p.val > ans.val && q.val > ans.val) {
                ans = ans.right;
            } else {
                break;
            }
        }
        return ans;
    }

    private ArrayList<TreeNode> getPath0(TreeNode root, TreeNode p) {
        ArrayList<TreeNode> path = new ArrayList<>();
        TreeNode node = root;
        while (node != p) {
            path.add(node);
            if (p.val < node.val) {
                node = node.left;
            } else {
                node = node.right;
            }
        }
        path.add(node);
        return path;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
