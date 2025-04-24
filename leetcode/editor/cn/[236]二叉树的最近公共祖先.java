//给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。
//
// 百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（
//一个节点也可以是它自己的祖先）。”
//
//
//
// 示例 1：
//
//
//输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
//输出：3
//解释：节点 5 和节点 1 的最近公共祖先是节点 3 。
//
//
// 示例 2：
//
//
//输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 4
//输出：5
//解释：节点 5 和节点 4 的最近公共祖先是节点 5 。因为根据定义最近公共祖先节点可以为节点本身。
//
//
// 示例 3：
//
//
//输入：root = [1,2], p = 1, q = 2
//输出：1
//
//
//
//
// 提示：
//
//
// 树中节点数目在范围 [2, 10⁵] 内。
// -10⁹ <= Node.val <= 10⁹
// 所有 Node.val 互不相同 。
// p != q
// p 和 q 均存在于给定的二叉树中。
//
// Related Topics 树 深度优先搜索 二叉树 👍 1535 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

//import top.dennyfly.datastructure.L06_Binary_Search_Tree.TreeNode;

import java.util.Set;
import java.util.Map;
import java.util.HashMap;
import java.util.HashSet;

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
 * 解法1：递归dfs
 * 解法2：存储父节点
 * 解法3：递归
 * #Tip
 * 1.注意二叉树和二叉搜索树的区别，二叉树不要求左边元素小于根节点，右边元素大于根节点；
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        return solution0(root, p, q);
    }

    /**
     * 递归dfs  遍历所有路径判断包含
     * 时间复杂度 O(n)   每个节点访问一次
     * 空间复杂度 O(n)   退化成链表的情况
     * #思路
     * 这个递归函数lsub表示左边包含p节点，rsub表示右边包含q节点，那么祖先就是当前节点，如果其中一个满足，也可以继续向下
     * 1.从根节点出发，分别找到到p和q的路径path；
     * 2.同步遍历两条路径，如果在某个节点上两个path的元素相同，那么说明有祖先节点，继续向下；
     * 3.直至遍历到最后，最后那个是最近的公共祖先；
     * 这里会遍历所有的路径，比第三种方法慢一点
     */
    TreeNode ans = null;

    public TreeNode solution1(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root, p, q);
        return ans;
    }

    public boolean dfs(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) {
            return false;
        }
        boolean lsub = dfs(root.left, p, q);
        boolean rsub = dfs(root.right, p, q);

        // 终止情况，分叉或者当前+一侧
        if ((lsub && rsub) || ((root.val == p.val || root.val == q.val) && (lsub || rsub))) {
            ans = root;
        }

        // 是否包含 左包含、右包含、一侧包含
        return lsub || rsub || (root.val == p.val || root.val == q.val);
    }

    /**
     * 存储父节点
     * 时间复杂度 O(n)   每个节点访问一次
     * 空间复杂度 O(n)   最坏的情况下退化成链表，递归层数
     * <p>
     * #思路
     * 1.从根节点dfs，记录每个节点和父节点的关系到hashmap；
     * 2.从一个节点p向上，p = p.parent，记录访问过路径到hashset；
     * 3.从另外一个节点q向上，q= q.parent，如果visted中包含q节点，说明交叉，返回该节点；
     */
    Map<Integer, TreeNode> parent = new HashMap<>();    // 记录每个节点的值和对应的父节点
    Set<Integer> visited = new HashSet<>();

    public TreeNode solution2(TreeNode root, TreeNode p, TreeNode q) {
        dfs(root);

        while (p != null) {
            visited.add(p.val);
            p = parent.get(p.val);
        }
        while (q != null) {
            if (visited.contains(q.val)) {
                return q;
            }
            q = parent.get(q.val);
        }
        return null;
    }

    private void dfs(TreeNode node) {
        if (node.left != null) {
            parent.put(node.left.val, node);
            dfs(node.left);
        }
        if (node.right != null) {
            parent.put(node.right.val, node);
            dfs(node.right);
        }
    }

    /**
     * 递归dfs  两侧分别查找
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 遇到p或者q就不用向下递归了，向上传就可以；
     * 找一个树的交叉点先在子树中找，如果子树中分别有一个，就说明当前节点返回就可以
     */
    public TreeNode solution3(TreeNode root, TreeNode p, TreeNode q) {
        return dfs3(root, p, q);
    }

    private TreeNode dfs3(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root.val == p.val || root.val == q.val) {
            return root;
        }

        TreeNode left = dfs3(root.left, p, q);
        TreeNode right = dfs3(root.right, p, q);
        if (left == null) {
            return right;
        }
        if (right == null) {
            return left;
        }
        return root;

    }

    public TreeNode solution0(TreeNode root, TreeNode p, TreeNode q) {
        return dfs0(root, p, q);
    }

    public TreeNode dfs0(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root.val == p.val || root.val == q.val) {
            return root;
        }
        TreeNode leftResult = dfs0(root.left, p, q);
        TreeNode rightResult = dfs0(root.right, p, q);
        if (leftResult == null) {
            return rightResult;
        }
        if (rightResult == null) {
            return leftResult;
        }
        return root;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
