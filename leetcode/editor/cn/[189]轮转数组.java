//给你一个数组，将数组中的元素向右轮转 k 个位置，其中 k 是非负数。
//
//
//
// 示例 1:
//
//
//输入: nums = [1,2,3,4,5,6,7], k = 3
//输出: [5,6,7,1,2,3,4]
//解释:
//向右轮转 1 步: [7,1,2,3,4,5,6]
//向右轮转 2 步: [6,7,1,2,3,4,5]
//向右轮转 3 步: [5,6,7,1,2,3,4]
//
//
// 示例 2:
//
//
//输入：nums = [-1,-100,3,99], k = 2
//输出：[3,99,-1,-100]
//解释:
//向右轮转 1 步: [99,-1,-100,3]
//向右轮转 2 步: [3,99,-1,-100]
//
//
//
// 提示：
//
//
// 1 <= nums.length <= 10⁵
// -2³¹ <= nums[i] <= 2³¹ - 1
// 0 <= k <= 10⁵
//
//
//
//
// 进阶：
//
//
// 尽可能想出更多的解决方案，至少有 三种 不同的方法可以解决这个问题。
// 你可以使用空间复杂度为 O(1) 的 原地 算法解决这个问题吗？
//
//
//
//
//
//
//
// Related Topics 数组 数学 双指针 👍 1400 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：额外数组
 * 解法2：环状替换
 * 解法3：数组翻转
 */
class Solution {
    public void rotate(int[] nums, int k) {
        solution0(nums, k);
    }

    /**
     * 额外数组
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     */
    public void solution1(int[] nums, int k) {
        int n = nums.length;
        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[(i + k) % n] = nums[i];    // 注意顺序，这里向右偏移，取模运算放在前面
        }
        System.arraycopy(temp, 0, nums, 0, n);
    }

    /**
     * 环状替换
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #思路
     * 使用一个临时变量，替换cur和cur+k的位置元素，最后会返回start，然后start向后偏移一位继续下次替换；
     * 一共需要循环n和k的最大公约数次，使用gcd(n,k)得出；
     * 遍历时记录start和cur、pre，循环过程中，temp = next，next = pre，pre = temp，cur = next
     */
    public void solution2(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        int count = gcd(n, k);  // 计算循环次数

        for (int start = 0; start < count; start++) {
            int cur = start;
            int pre = nums[start];
            do {
                int next = (cur + k) % n;

                int temp = nums[next];

                nums[next] = pre;

                pre = temp;
                cur = next;
            } while (cur != start);
        }
    }

    // 最大公约数 greatest common divisor
    private int gcd(int n, int k) {
        return k > 0 ? gcd(k, n % k) : n;
    }

    /**
     * 数组翻转
     * 时间复杂度 O(n)   一共翻转三次
     * 空间复杂度 O(1)
     * #思路
     * 首先翻转整个数组，然后翻转0,k%n-1，然后翻转k%n,n-1，一共三次；
     */
    public void solution3(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] nums, int l, int r) {
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
    }

    public void solution0(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        rs(nums, 0, n - 1);
        rs(nums, 0, k - 1);
        rs(nums, k, n - 1);
    }

    private void rs(int[] nums, int l, int r) {
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
