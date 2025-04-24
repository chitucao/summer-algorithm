//给定一个二叉树的 root ，确定它是否是一个 完全二叉树 。
//
// 在一个 完全二叉树 中，除了最后一个关卡外，所有关卡都是完全被填满的，并且最后一个关卡中的所有节点都是尽可能靠左的。它可以包含 1 到 2ʰ 节点之间的最
//后一级 h 。
//
//
//
// 示例 1：
//
//
//
//
//输入：root = [1,2,3,4,5,6]
//输出：true
//解释：最后一层前的每一层都是满的（即，结点值为 {1} 和 {2,3} 的两层），且最后一层中的所有结点（{4,5,6}）都尽可能地向左。
//
//
// 示例 2：
//
//
//
//
//输入：root = [1,2,3,4,5,null,7]
//输出：false
//解释：值为 7 的结点没有尽可能靠向左侧。
//
//
//
//
// 提示：
//
//
// 树的结点数在范围 [1, 100] 内。
// 1 <= Node.val <= 1000
//
// Related Topics 树 广度优先搜索 二叉树 👍 182 👎 0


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
import java.util.*;

/**
 * 解法1：编号BFS
 * 解法2：层序遍历
 */
class Solution {
    public boolean isCompleteTree(TreeNode root) {
        return solution0(root);
    }

    /**
     * 广度优先搜索
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 左孩子指针顺序2n，右孩子指针2n+1，给对应节点编号，如果顺序排序，最后一个节点的编号等于size；
     */
    private static class ANode {
        private TreeNode node;
        private int code;

        public ANode(TreeNode node, int code) {
            this.node = node;
            this.code = code;
        }
    }

    public boolean solution1(TreeNode root) {
        List<ANode> nodes = new ArrayList<>();
        nodes.add(new ANode(root, 1));
        int i = 0;
        while (i < nodes.size()) {
            ANode aNode = nodes.get(i++);
            if (aNode.node != null) {
                nodes.add(new ANode(aNode.node.left, 2 * i));
                nodes.add(new ANode(aNode.node.right, 2 * i + 1));
            }
        }
        return nodes.get(i - 1).code == nodes.size();
    }

    /**
     * 层序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 层序遍历，判断子节点是否有一个为空为结束标志，然后判断是否还有下一个节点
     */
    public boolean solution2(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean ended = false;
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                ended = true;
            } else {
                if (node != null && ended) {
                    return false;
                }
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return true;
    }

    class BNode {
        TreeNode node;
        int pos;

        public BNode(TreeNode node, int pos) {
            this.node = node;
            this.pos = pos;
        }
    }

    public boolean solution0(TreeNode root) {
        if (root == null) {
            return true;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean ended = false;
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                ended = true;
            } else {
                if (ended) {
                    return false;
                }
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return true;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
