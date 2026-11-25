//给你二叉搜索树的根节点 root 和一个目标值 target ，请在该二叉搜索树中找到最接近目标值 target 的数值。如果有多个答案，返回最小的那个。
//
// 
//
// 示例 1： 
// 
// 
//输入：root = [4,2,5,1,3], target = 3.714286
//输出：4
// 
//
// 示例 2： 
//
// 
//输入：root = [1], target = 4.428571
//输出：1
// 
//
// 
//
// 提示： 
//
// 
// 树中节点的数目在范围 [1, 10⁴] 内 
// 0 <= Node.val <= 10⁹ 
// -10⁹ <= target <= 10⁹ 
// 
//
// Related Topics 树 深度优先搜索 二叉搜索树 二分查找 二叉树 👍 177 👎 0

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

/**
 * 解法1：中序遍历+自定义比较器
 * 解法2：迭代栈中序遍历过程中比较     PF(元素索引相对靠前时)
 * 解法3：二分查找                   PF(元素索引大于中值时)
 */
class Solution {
    public int closestValue(TreeNode root, double target) {
        return solution1(root, target);
    }

    /**
     * 中序遍历+自定义比较器
     * 时间复杂度 O(n)    中序遍历所有节点
     * 空间复杂度 O(n)    树节点数组的空间
     */
    public int solution1(TreeNode root, double target) {
        List<Integer> nums = new ArrayList<>();
        inOrder(root, nums);

        return Collections.min(nums, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                double o1Diff = Math.abs(o1 - target);
                double o2Diff = Math.abs(o2 - target);
                if (o1Diff < o2Diff || (o1Diff == o2Diff && o1 < o2)) {
                    return -1;
                } else {
                    return 1;
                }
            }
        });

    }

    private void inOrder(TreeNode root, List<Integer> nums) {
        if (root == null) {
            return;
        }
        inOrder(root.left, nums);
        nums.add(root.val);
        inOrder(root.right, nums);
    }

    /**
     * 迭代栈
     * 时间复杂度 O(k)   该元素在中序遍历中的索引位置
     * 空间复杂度 O(h)   栈空间，树的高度
     *
     * #思路
     * 在中序遍历过程中比较前后两个元素和目标值的差距，适用于中序遍历距离比较短的情况
     */
    public int solution2(TreeNode root, double target) {
        Stack<TreeNode> stack = new Stack<>();
        int pred = Integer.MIN_VALUE;
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            if (pred <= target && target < root.val) {
                double predDiff = Math.abs(pred - target);
                double curDiff = Math.abs(root.val - target);
                // 中序遍历是从小到大，所以相等时，先返回pred
                if (predDiff < curDiff || predDiff == curDiff) {
                    return pred;
                } else {
                    return root.val;
                }
            }
            pred = root.val;
            root = root.right;
        }
        return pred;
    }

    /**
     * 二分查找
     * 时间复杂度 O(H)   最差是树的高度
     * 空间复杂度 O(1)
     *
     * #思路
     * 当第二种思路的元素索引位置大于中值时，这个方法会更快一点，并且这个方法没有栈的空间开销
     */
    public int solution3(TreeNode root, double target) {
        int val, closet = root.val;
        while (root != null) {
            val = root.val;
            // 将当前值和之前的最小值做对比
            double curDiff = Math.abs(val - target);
            double oldDiff = Math.abs(closet - target);

            // 这里有两种情况，一种是距离更小，一种是距离相等但是值更小
            if (curDiff < oldDiff || (curDiff == oldDiff && val < closet)) {
                closet = val;
            }
            root = target < root.val ? root.left : root.right;
        }
        return closet;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
