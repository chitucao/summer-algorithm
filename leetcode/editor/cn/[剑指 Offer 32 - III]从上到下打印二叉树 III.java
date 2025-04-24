//请实现一个函数按照之字形顺序打印二叉树，即第一行按照从左到右的顺序打印，第二层按照从右到左的顺序打印，第三行再按照从左到右的顺序打印，其他行以此类推。
//
//
//
// 例如:
//给定二叉树: [3,9,20,null,null,15,7],
//
//     3
//   / \
//  9  20
//    /  \
//   15   7
//
//
// 返回其层次遍历结果：
//
// [
//  [3],
//  [20,9],
//  [15,7]
//]
//
//
//
//
// 提示：
//
//
// 节点总数 <= 1000
//
// Related Topics 树 广度优先搜索 二叉树 👍 181 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;
import java.util.stream.Collectors;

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
 * 解法1：层序遍历+双端队列
 * 解法2：层序遍历+双端队列（冗余优化）
 * 解法3：层序遍历+倒序
 */
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        return solution0(root);
    }

    /**
     * 层序遍历+双端队列
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #Tip
     * 1.这里同一层冗余了多次判断
     */
    public List<List<Integer>> solution1(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if (root != null) {
            queue.offer(root);
        }
        while (!queue.isEmpty()) {
            int size = queue.size();
            LinkedList<Integer> level = new LinkedList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (res.size() % 2 == 0) {
                    level.addLast(node.val);    // 队尾FIFO
                } else {
                    // 如果是ArrayList，想实现倒序，可以使用add(0,node.val);
                    level.addFirst(node.val);
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            res.add(level);
        }
        return res;
    }

    /**
     * 层序遍历+双端队列（奇偶逻辑分离）
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public List<List<Integer>> solution2(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Deque<TreeNode> deque = new LinkedList<>();
        if (root != null) {
            deque.offer(root);
        }
        List<Integer> level;
        while (!deque.isEmpty()) {
            int size = deque.size();
            level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                // 从左向右打印
                TreeNode node = deque.removeFirst();
                level.add(node.val);
                // 先左后右加入下层节点
                if (node.left != null) {
                    deque.addLast(node.left);
                }
                if (node.right != null) {
                    deque.addLast(node.right);
                }
            }
            res.add(level);
            if (deque.isEmpty()) {
                break;
            }
            size = deque.size();
            level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                // 从右向左打印
                TreeNode node = deque.removeLast();
                level.add(node.val);
                // 先右后左加入下层节点
                if (node.right != null) {
                    deque.addFirst(node.right);
                }
                if (node.left != null) {
                    deque.addFirst(node.left);
                }
            }
            res.add(level);
        }
        return res;
    }

    /**
     * 层序遍历+倒序
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public List<List<Integer>> solution3(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        if (root != null) {
            queue.add(root);
        }
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            if (res.size() % 2 == 1) {
                Collections.reverse(level);
            }
            res.add(level);
        }
        return res;
    }

    public List<List<Integer>> solution0(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) {
            return res;
        }
        Deque<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.removeFirst();
                level.add(node.val);
                if (node.left != null) {
                    queue.addLast(node.left);
                }
                if (node.right != null) {
                    queue.addLast(node.right);
                }
            }
            res.add(level);
            if(queue.isEmpty()){
                break;
            }
            size = queue.size();
            level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.removeLast();
                level.add(node.val);
                if (node.right != null) {
                    queue.addFirst(node.right);
                }
                if (node.left != null) {
                    queue.addFirst(node.left);
                }
            }


            res.add(level);
        }

        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
