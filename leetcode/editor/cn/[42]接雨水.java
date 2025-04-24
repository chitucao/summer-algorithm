//给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。
//
//
//
// 示例 1：
//
//
//
//
//输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
//输出：6
//解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。
//
//
// 示例 2：
//
//
//输入：height = [4,2,0,3,2,5]
//输出：9
//
//
//
//
// 提示：
//
//
// n == height.length
// 1 <= n <= 2 * 10⁴
// 0 <= height[i] <= 10⁵
//
// Related Topics 栈 数组 双指针 动态规划 单调栈 👍 3079 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

import java.util.Stack;

/**
 * 解法1：动态规划
 * 解法2：单调栈
 * 解法3：双指针
 */
class Solution {
    public int trap(int[] height) {
        return solution0(height);
    }

    /**
     * 动态规划
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * <p>
     * 对于下标 i，下雨后水能到达的最大高度等于下标 i 两边的最大高度的最小值，
     * 下标 i 处能接的雨水量等于下标 i 处的水能到达的最大高度减去 height[i]。
     * <p>
     * #思路
     * 1.定义两个变量，leftMax[i] 表示从0到i位置中最大的高度，rightMax表示从i到length-1位置中最大的高度；
     * 2.1 转移方程 leftMax[0] = height[0],leftMax[i] = max(height[i],leftMax[i-1])；
     * 2.2 转移方程 rightMax[length -1] = height[length -1],rightMax[i] = max[height[i],rightMax[i+1]]；
     * 3.首先遍历拿到两个状态方程的状态，然后当前i位置的雨水高度等于min(leftMax[i],rightMax[i]) - height[i]；
     * <p>
     * 遍历每一列，然后分别求出这一列两边最高的墙。找出较矮的一端，和当前列的高度比较，结果就是上边的三种情况。
     */
    public int solution1(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }

        int n = height.length;

        int[] leftMax = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }

        int[] rightMax = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }

        int ans = 0;
        for (int i = 0; i < n; i++) {
            // 这里math.min(l,r)至少也等于该元素本身
            ans += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return ans;
    }

    /**
     * 单调栈
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 维护一个单调递减的栈，维护栈顶元素top，左边元素left；
     * 如果height[i] <= height[top]，加入栈中；
     * 如果height[i] > height[top]，拿到lefthei处的元素计算出当前能够积累的雨水量，注意忽略这时栈可能为空没有left元素；
     * 这是一个循环的过程，直至单调栈为空，继续加入后面的元素维护单调栈；
     */
    public int solution2(int[] height) {
        if (height == null || height.length == 0) {
            return 0;
        }
        int n = height.length;
        Stack<Integer> stack = new Stack<>();
        int ans = 0;

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int top = stack.pop();
                if (stack.isEmpty()) {
                    break;
                }
                int left = stack.peek();
                int curWidth = i - left - 1;
                int curHeight = Math.min(height[left], height[i]) - height[top];
                ans += curWidth * curHeight;
            }
            stack.push(i);  // 加入当前元素是每次都需要的
        }
        return ans;
    }

    /**
     * 双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 1.定义两个碰撞指针left、right，以及两个变量leftMax和rightMax记录当前走过的最大值；
     * 2.如果height[left] < height[right]（坑定leftMax < rightMax），则计算leftMax - height[left]累计；
     * 3.如果height[left] >= height[right]，则计算rightMax - height[right]累积；
     */
    public int solution3(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int ans = 0;

        while (left < right) {
            // 更新最大值
            leftMax = Math.max(leftMax, height[left]);
            rightMax = Math.max(rightMax, height[right]);

            if (height[left] < height[right]) { // 说明leftMax < rightMax
                ans += leftMax - height[left];
                left++;
            } else {
                ans += rightMax - height[right];
                right--;
            }
        }
        return ans;
    }


    public int solution0(int[] height) {
        if (height == null || height.length <= 1) {
            return 0;
        }
        int n = height.length;
        int ans = 0;
        int l = 0;
        int r = n - 1;

        int lMax = 0;
        int rMax = 0;

        while (l < r) {
            lMax = Math.max(lMax, height[l]);
            rMax = Math.max(rMax, height[r]);

            if (height[l] < height[r]) {
                ans += lMax - height[l];
                l++;
            } else {
                ans += rMax - height[r];
                r--;
            }
        }
        return ans;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
