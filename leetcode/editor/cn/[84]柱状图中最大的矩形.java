//给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。 
//
// 求在该柱状图中，能够勾勒出来的矩形的最大面积。 
//
// 
//
// 示例 1: 
//
// 
//
// 
//输入：heights = [2,1,5,6,2,3]
//输出：10
//解释：最大的矩形为图中红色区域，面积为 10
// 
//
// 示例 2： 
//
// 
//
// 
//输入： heights = [2,4]
//输出： 4 
//
// 
//
// 提示： 
//
// 
// 1 <= heights.length <=10⁵ 
// 0 <= heights[i] <= 10⁴ 
// 
//
// Related Topics 栈 数组 单调栈 👍 2238 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1：枚举高度中心扩展
 * 解法2：单调栈三次遍历
 */
class Solution {
    public int largestRectangleArea(int[] heights) {
        return solution2(heights);
    }

    /**
     * 枚举高度中心扩展
     * 时间复杂度 O(n^2)  这里会超时
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 枚举每个位置的高度向左、向右扩展（如果扩展的值大于当前的高度，没可以扩展）
     */
    public int solution1(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        int n = heights.length;
        int ans = 0;
        for (int mid = 0; mid < n; mid++) {
            int l = mid;
            int r = mid;
            while (l - 1 >= 0 && heights[l - 1] >= heights[mid]) {
                l--;
            }
            while (r + 1 < n && heights[r + 1] >= heights[mid]) {
                r++;
            }
            ans = Math.max(ans, (r - l + 1) * heights[mid]);
        }
        return ans;
    }

    /**
     * 单调栈
     * 时间复杂度 O(n)   两次遍历构建单调栈，一次遍历求出结果，后面的求结果也可以放在第二次遍历一起
     * 空间复杂度 O(n)
     * <p>
     * #思路
     * 两次遍历找到左右两侧最近的高度小于 h 的柱子
     */
    public int solution2(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];

        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();  // 这里的默认值是-1，也就是都比当前元素大的情况，就是边界值
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();  // 这里的默认值是n
            stack.push(i);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, (right[i] - left[i] - 1) * heights[i]);
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
