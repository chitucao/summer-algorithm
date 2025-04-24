//给定一个二叉树的 根节点 root，想象自己站在它的右侧，按照从顶部到底部的顺序，返回从右侧所能看到的节点值。 
//
// 
//
// 示例 1: 
//
// 
//
// 
//输入: [1,2,3,null,5,null,4]
//输出: [1,3,4]
// 
//
// 示例 2: 
//
// 
//输入: [1,null,3]
//输出: [1,3]
// 
//
// 示例 3: 
//
// 
//输入: []
//输出: []
// 
//
// 
//
// 提示: 
//
// 
// 二叉树的节点个数的范围是 [0,100] 
// -100 <= Node.val <= 100 
// 
// Related Topics 树 深度优先搜索 广度优先搜索 二叉树 👍 643 👎 0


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
 * 解法1：栈dfs
 * 解法2：队列bfs
 */
class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        return solution0(root);
    }

    /**
     * 栈dfs
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 使用两个栈，一个节点栈，一个深度栈，以及一个哈希映射记录深度和右侧节点的关系
     * 1.右侧节点每次先出栈，对应哈希映射只记录右侧深度对应的值
     */
    public List<Integer> solution1(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        Map<Integer, Integer> rightViewMap = new HashMap<>();   // 深度和右侧节点的映射

        Stack<TreeNode> nodeStack = new Stack<>();  // 节点栈
        Stack<Integer> depthStack = new Stack<>();  // 深度栈
        nodeStack.push(root);
        depthStack.push(0);

        int maxDepth = -1;

        while (!nodeStack.isEmpty()) {
            TreeNode node = nodeStack.pop();
            int depth = depthStack.pop();

            if (node != null) {
                // 注意只有node不为空时才能更新maxDepth的值，并且下面作比较的只能是depth
                maxDepth = Math.max(maxDepth, depth);

                // 只记录一次，对应右边节点
                if (!rightViewMap.containsKey(depth)) {
                    rightViewMap.put(depth, node.val);
                }

                // 所以这里是右边先出队
                nodeStack.push(node.left);
                nodeStack.push(node.right);
                depthStack.push(depth + 1);
                depthStack.push(depth + 1);
            }
        }
        for (Integer value : rightViewMap.values()) {
            res.add(value);
        }
        return res;
    }

    /**
     * bfs
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 思路和上面一样，只不过这里两个栈变成了队列，并且队列每次循环重新put就好，队尾元素就是最右边元素
     */
    public List<Integer> solution2(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        Map<Integer, Integer> rightViewMap = new HashMap<>();

        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<Integer> depthQueue = new LinkedList<>();
        nodeQueue.add(root);
        depthQueue.add(0);


        int maxDepth = -1;

        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.remove();
            int depth = depthQueue.remove();

            if (node != null) {
                // 注意只有node不为空时才能更新maxDepth的值，并且下面作比较的只能是depth
                maxDepth = Math.max(maxDepth, depth);

                rightViewMap.put(depth, node.val);

                // 结合上面的map，最右边的元素最后更新视图
                nodeQueue.add(node.left);
                nodeQueue.add(node.right);
                depthQueue.add(depth + 1);
                depthQueue.add(depth + 1);
            }
        }
        for (Integer value : rightViewMap.values()) {
            res.add(value);
        }
        return res;
    }

    public List<Integer> solution0(TreeNode root) {
//        List<Integer> res = new ArrayList<>();
//        if (root == null) {
//            return res;
//        }
//
//        Map<Integer, Integer> rightViewMap = new HashMap<>();
//        Stack<TreeNode> nodeStack = new Stack<>();
//        Stack<Integer> depthStack = new Stack<>();
//        nodeStack.add(root);
//        depthStack.add(0);
//
//        int maxDepth = -1;
//
//        while (!nodeStack.isEmpty()) {
//            TreeNode node = nodeStack.pop();
//            int depth = depthStack.pop();
//
//
//            if (node != null) {
//                maxDepth = Math.max(maxDepth, depth);
//                if (!rightViewMap.containsKey(maxDepth)) {
//                    rightViewMap.put(maxDepth, node.val);
//                }
//
//                nodeStack.add(node.left);
//                nodeStack.add(node.right);
//                depthStack.add(depth + 1);
//                depthStack.add(depth + 1);
//            }
//        }
//
//        for (Integer val : rightViewMap.values()) {
//            res.add(val);
//        }
//        return res;

        List<Integer> res = new ArrayList<>();
        if (root == null) {
            return res;
        }

        Map<Integer, Integer> rightViewMap = new HashMap<>();
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<Integer> depthQueue = new LinkedList<>();
        nodeQueue.add(root);
        depthQueue.add(0);
        int maxDepth = -1;

        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.remove();
            int depth = depthQueue.remove();

            if (node != null) {
                maxDepth = Math.max(maxDepth, depth);

                rightViewMap.put(maxDepth, node.val);

                nodeQueue.add(node.left);
                nodeQueue.add(node.right);
                depthQueue.add(depth + 1);
                depthQueue.add(depth + 1);
            }
        }

        for (Integer value : rightViewMap.values()) {
            res.add(value);
        }

        return res;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
