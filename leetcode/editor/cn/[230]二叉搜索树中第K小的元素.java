//给定一个二叉搜索树的根节点 root ，和一个整数 k ，请你设计一个算法查找其中第 k 个最小元素（从 1 开始计数）。
//
//
//
// 示例 1：
//
//
//输入：root = [3,1,4,null,2], k = 1
//输出：1
//
//
// 示例 2：
//
//
//输入：root = [5,3,6,2,4,null,null,1], k = 3
//输出：3
//
//
//
//
//
//
// 提示：
//
//
// 树中的节点数为 n 。
// 1 <= k <= n <= 10⁴
// 0 <= Node.val <= 10⁴
//
//
//
//
// 进阶：如果二叉搜索树经常被修改（插入/删除操作）并且你需要频繁地查找第 k 小的值，你将如何优化算法？
//
// Related Topics 树 深度优先搜索 二叉搜索树 二叉树 👍 694 👎 0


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

import java.util.Map;
import java.util.HashMap;
import java.util.Stack;

/**
 * 解法1：中序遍历
 * 解法2：记录子树的结点数
 */
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        return solution0(root, k);
    }

    /**
     * 中序遍历
     * 时间复杂度 O(logn + k)    logn是到达最小节点，也就是树的高度，k是遍历找到d第k小的数
     * 空间复杂度 O(logn)        栈的空间复杂度
     */
    public int solution1(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            cur = stack.pop();
            --k;
            if (k == 0) {
                break;
            }
            cur = cur.right;
        }
        return cur.val;
    }

    /**
     * 中序遍历
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 定义一个装饰的二叉树，增加记录子节点的数量，然后从根节点二分查找
     */
    public int solution2(TreeNode root, int k) {
        MyBst myBst = new MyBst(root);
        return myBst.findKth(k);
    }

    class MyBst {
        TreeNode root;
        Map<TreeNode, Integer> map;

        public MyBst(TreeNode root) {
            this.root = root;
            this.map = new HashMap<>();
            countNodeNum(root);
        }

        public int findKth(int k) {
            TreeNode cur = root;
            while (cur != null) {
                int left = getNodeNum(cur.left);
                if (k - 1 > left) {  // 注意这里是和k-1比较，还有个root节点
                    cur = cur.right;
                    k -= left + 1;  // 这里也排除掉了root节点
                } else if (k - 1 == left) {
                    break;
                } else {
                    cur = cur.left;
                }
            }
            return cur.val;
        }

        private int countNodeNum(TreeNode root) {
            if (root == null) {
                return 0;
            }
            map.put(root, 1 + countNodeNum(root.left) + countNodeNum(root.right));
            return map.get(root);
        }

        private int getNodeNum(TreeNode node) {
            return map.getOrDefault(node, 0);
        }
    }

    public int solution0(TreeNode root, int k) {
//        Stack<TreeNode> stack = new Stack<>();
//        TreeNode cur = root;
//        while (cur != null || !stack.isEmpty()) {
//            while (cur != null) {
//                stack.push(cur);
//                cur = cur.left;
//            }
//            cur = stack.pop();
//            if (--k == 0) {
//                break;
//            }
//            cur = cur.right;
//        }
//        return cur.val;

        MyBst0 myBst0 = new MyBst0(root);
        return myBst0.findKth(k);
    }

    class MyBst0 {
        TreeNode root;
        Map<TreeNode, Integer> map;

        public MyBst0(TreeNode root) {
            this.root = root;
            map = new HashMap<>();
            countNodeNum(root);
        }

        public int findKth(int k) {
            TreeNode cur = root;
            while (cur != null) {
                int left = getNodeNum(cur.left);
                if (k - 1 > left) {
                    cur = cur.right;
                    k -= left + 1;
                } else if (k - 1 == left) {
                    break;
                } else {
                    cur = cur.left;
                }
            }
            return cur.val;
        }

        public int getNodeNum(TreeNode root) {
            if (root == null) {
                return 0;
            }
            return map.get(root);
        }

        private int countNodeNum(TreeNode root) {
            if (root == null) {
                return 0;
            }
            int count = 1 + countNodeNum(root.left) + countNodeNum(root.right);
            map.put(root, count);
            return count;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
