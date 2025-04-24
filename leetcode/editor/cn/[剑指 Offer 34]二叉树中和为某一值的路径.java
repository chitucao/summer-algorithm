//给你二叉树的根节点 root 和一个整数目标和 targetSum ，找出所有 从根节点到叶子节点 路径总和等于给定目标和的路径。
//
// 叶子节点 是指没有子节点的节点。
//
//
//
// 示例 1：
//
//
//
//
//输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
//输出：[[5,4,11,2],[5,8,4,5]]
//
//
// 示例 2：
//
//
//
//
//输入：root = [1,2,3], targetSum = 5
//输出：[]
//
//
// 示例 3：
//
//
//输入：root = [1,2], targetSum = 0
//输出：[]
//
//
//
//
// 提示：
//
//
// 树中节点总数在范围 [0, 5000] 内
// -1000 <= Node.val <= 1000
// -1000 <= targetSum <= 1000
//
//
// 注意：本题与主站 113 题相同：https://leetcode-cn.com/problems/path-sum-ii/
// Related Topics 树 深度优先搜索 回溯 二叉树 👍 292 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.*;
import java.util.stream.Collectors;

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

/**
 * 解法1：回溯+dfs
 * 解法2：bfs+哈希表
 * <p>
 *
 * @Other 判断该路径是否存在
 */
class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int target) {
        return solution0(root, target);
    }

    /**
     * 回溯 深度优先搜索
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     */
    List<List<Integer>> res = new ArrayList<>();
    Deque<Integer> path = new LinkedList<>();

    public List<List<Integer>> solution1(TreeNode root, int target) {
        dfs(root, target);
        return res;
    }

    private void dfs(TreeNode root, int target) {
        if (root == null) {
            return;
        }

        // 注意是addLast
        path.addLast(root.val);
        target -= root.val;

        // 找到一条合适的路径
        if (root.left == null && root.right == null && target == 0) {
            res.add(new LinkedList<>(path));
            // 注意这里不要return
        }

        dfs(root.left, target);
        dfs(root.right, target);
        path.pollLast();  // 记得复位
    }

    /**
     * bfs+哈希表
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义一个层序遍历队列和路径和队列，这两个队列同步取出，其实就是枚举每层的所有节点和对应的路径和；
     * 2.用一个hashmap记录当前节点和父节点的关系，用于最后找出路径；
     */
    List<List<Integer>> res2 = new LinkedList<List<Integer>>();
    Map<TreeNode, TreeNode> map = new HashMap<>();

    public List<List<Integer>> solution2(TreeNode root, int target) {
        if (root == null) {
            return res2;
        }

        Queue<TreeNode> nodeQueue = new LinkedList<>(); // 节点队列
        Queue<Integer> sumQueue = new LinkedList<>();   // 路径和队列
        nodeQueue.offer(root);
        sumQueue.offer(0);

        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.poll();
            int rec = sumQueue.poll() + node.val;

            // 找到合适的叶子路径
            if (node.left == null && node.right == null) {
                if (rec == target) {
                    getPath(node);
                }
            } else {
                if (node.left != null) {
                    map.put(node.left, node);
                    nodeQueue.add(node.left);
                    sumQueue.offer(rec);
                }
                if (node.right != null) {
                    map.put(node.right, node);
                    nodeQueue.add(node.right);
                    sumQueue.offer(rec);
                }
            }
        }
        return res2;
    }

    private void getPath(TreeNode node) {
        List<Integer> path = new LinkedList<>();
        while (node != null) {
            path.add(node.val);
            node = map.get(node);
        }
        Collections.reverse(path);
        res2.add(new LinkedList<>(path));
    }

    /**
     * 判断和为target的路径是否存在
     * dfs
     */
    private boolean dfsBoolean1(TreeNode root, int sum) {
        // 第一步
        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null && root.val == sum) {
            return true;
        }

        boolean res = false;
        if (root.left != null) {
            res = res || dfsBoolean1(root.left, sum - root.val);
        }
        if (root.right != null) {
            res = res || dfsBoolean1(root.right, sum - root.val);
        }
        return res;
    }

    /**
     * 判断和为target的路径是否存在
     * 递归
     */
    private boolean dfsBoolean2(TreeNode root, int sum) {
        // 第一步
        if (root == null) {
            return false;
        }

        if (root.left == null && root.right == null) {
            return root.val == sum;
        }

        return dfsBoolean2(root.left, sum - root.val) || dfsBoolean2(root.right, sum - root.val);
    }

    public List<List<Integer>> solution0(TreeNode root, int target) {
        dfs0(root, target);
        return res;
    }

    private void dfs0(TreeNode root, int target) {
        if (root == null) {
            return;
        }

        path.addLast(root.val);
        target -= root.val;
        if (target == 0 && root.left == null && root.right == null) {
            res.add(new LinkedList<>(path));
        }
        dfs0(root.left, target);
        dfs0(root.right, target);
        path.removeLast();
    }
}
//leetcode submit region end(Prohibit modification and deletion)
