//给你二叉树的根节点 root 和一个整数目标和 targetSum ，找出所有 从根节点到叶子节点 路径总和等于给定目标和的路径。 
//
// 叶子节点 是指没有子节点的节点。 
//
// 
// 
// 
//
// 示例 1： 
//
// 
//输入：root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
//输出：[[5,4,11,2],[5,8,4,5]]
// 
//
// 示例 2： 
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
// 
// Related Topics 树 深度优先搜索 回溯 二叉树 👍 681 👎 0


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
import java.util.stream.Collectors;

/**
 * 解法1：回溯+dfs
 * 解法2：bfs+hashMap
 */
class Solution {

//    public class TreeNode {
//        int val;
//        TreeNode left;
//        TreeNode right;
//
//        TreeNode() {
//        }
//
//        TreeNode(int val) {
//            this.val = val;
//        }
//
//        TreeNode(int val, TreeNode left, TreeNode right) {
//            this.val = val;
//            this.left = left;
//            this.right = right;
//        }
//    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        return solution0(root, targetSum);
    }

    /**
     * 回溯dfs
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * #思路
     * 记录路径使用双向队列，这里的sum用的是减法
     */
    List<List<Integer>> res = new ArrayList<>();
    Deque<Integer> path = new LinkedList<>();

    public List<List<Integer>> solution1(TreeNode root, int target) {
        dfs(root, target);
        return res;
    }

    private void dfs(TreeNode node, int target) {
        if (node == null) {
            return;
        }
        path.addLast(node.val);
        target -= node.val;
        if (node.left == null && node.right == null && target == 0) {
            res.add(new LinkedList<>(path));
        }
        dfs(node.left, target);
        dfs(node.right, target);
        path.pollLast();  // 复位
    }

    /**
     * bfs+哈希表
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(n)
     * #思路
     * 1.定义一个层序遍历队列和路径和队列，这两个队列同步取出，其实就是枚举每层的所有节点和对应的路径和；
     * 2.用一个hashmap记录当前节点和父节点的关系，用于最后找出路径；
     * 这里的sum是从上往下的加法；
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

    List<List<Integer>> res0 = new LinkedList<>();    // 结果
    Deque<Integer> path0 = new LinkedList<>();       // 一条路径
    Map<TreeNode, TreeNode> map0 = new HashMap();


    public List<List<Integer>> solution0(TreeNode node, int targetSum) {
//        dfs0(node, targetSum);
//        return res0;

        if (node == null) {
            return res0;
        }

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<Integer> sumQueue = new LinkedList<>();
        nodeQueue.add(node);
        sumQueue.add(0);

        while (!nodeQueue.isEmpty()) {
            TreeNode cur = nodeQueue.poll();
            int sumTemp = sumQueue.poll() + cur.val;

            if (cur.left == null && cur.right == null) {
                if (sumTemp == targetSum) {
                    getPath0(cur);
                }
            }else{
                if (cur.left != null) {
                    nodeQueue.add(cur.left);
                    sumQueue.add(sumTemp);
                    map0.put(cur.left, cur);
                }

                if (cur.right != null) {
                    nodeQueue.add(cur.right);
                    sumQueue.add(sumTemp);
                    map0.put(cur.right, cur);
                }
            }


        }

        return res0;
    }

    private void getPath0(TreeNode node) {
        List<Integer> path = new LinkedList<>();
        while (node != null) {
            path.add(node.val);
            node = map0.get(node);
        }
        Collections.reverse(path);
        res0.add(path);
    }

    private void dfs0(TreeNode node, int targetSum) {
        // 回溯dfs
        if (node == null) {
            return;
        }

        path.addLast(node.val);
        targetSum -= node.val;
        if (node.left == null && node.right == null && targetSum == 0) {
            res0.add(new LinkedList<>(path));
        }

        dfs0(node.left, targetSum);
        dfs0(node.right, targetSum);
        path.pollLast();
    }


}
//leetcode submit region end(Prohibit modification and deletion)
