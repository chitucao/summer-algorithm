//输入一个整数数组，判断该数组是不是某二叉搜索树的后序遍历结果。如果是则返回 true，否则返回 false。假设输入的数组的任意两个数字都互不相同。 
//
// 
//
// 参考以下这颗二叉搜索树： 
//
//      5
//    / \
//   2   6
//  / \
// 1   3 
//
// 示例 1： 
//
// 输入: [1,6,3,2,5]
//输出: false 
//
// 示例 2： 
//
// 输入: [1,3,2,6,5]
//输出: true 
//
// 
//
// 提示： 
//
// 
// 数组长度 <= 1000 
// 
// Related Topics 栈 树 二叉搜索树 递归 二叉树 单调栈 👍 438 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1：递归分治
 * 解法2：辅助单调栈
 */
class Solution {
    public boolean verifyPostorder(int[] postorder) {
        return solution2(postorder);
    }

    /**
     * 递归分治
     * 时间复杂度 O(n^2) 每轮遍历减去一个根节点，需要遍历所有的节点
     * 空间复杂度 O(n)
     * #思路
     * 1.最后一个节点为root，从左到右第一个大于root的节点为右孩子m，前面都是左孩子i~m-1，右孩子是m~j-1;
     * 2.要满足右孩子的节点都需要大于根节点，左孩子节点都小于根节点（前面已经判断过了）；
     */
    public boolean solution1(int[] postorder) {
        return recur(postorder, 0, postorder.length - 1);
    }

    private boolean recur(int[] postorder, int i, int j) {
        // 只剩下一个元素
        if (i >= j) {
            return true;
        }
        // 找到右节点
        int p = i;
        while (postorder[p] < postorder[j]) {
            p++;
        }
        int m = p;
        // 右子树都比根节点大
        while (postorder[p] > postorder[j]) {
            p++;
        }
        return p == j && recur(postorder, i, m - 1) && recur(postorder, m, j - 1);
    }

    /**
     * 辅助单调栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 1.后续遍历的倒序 中、右、左 是 前序遍历 中、左、右的镜像；
     * 2.倒序遍历，当找到递增序列中的第一个递减元素时，这个是靠近根节点的左孩子，此时可以利用栈更新新的根节点；
     * 3.必须满足所有后续元素小于根节点，根节点默认设置为最大（理解为root为最大那个节点的左孩子）；
     */
    public boolean solution2(int[] postorder) {
        Stack<Integer> stack = new Stack<>();
        int root = Integer.MAX_VALUE;
        for (int i = postorder.length - 1; i >= 0; i--) {
            if (postorder[i] > root) {
                return false;
            }
            while (!stack.isEmpty() && stack.peek() > postorder[i]) {
                root = stack.pop();
            }
            stack.add(postorder[i]);
        }
        return true;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
