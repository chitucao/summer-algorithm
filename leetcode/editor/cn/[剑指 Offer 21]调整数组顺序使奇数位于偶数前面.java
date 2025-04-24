//输入一个整数数组，实现一个函数来调整该数组中数字的顺序，使得所有奇数在数组的前半部分，所有偶数在数组的后半部分。 
//
// 
//
// 示例： 
//
// 
//输入：nums = [1,2,3,4]
//输出：[1,3,2,4] 
//注：[3,1,2,4] 也是正确的答案之一。 
//
// 
//
// 提示： 
//
// 
// 0 <= nums.length <= 50000 
// 0 <= nums[i] <= 10000 
// 
// Related Topics 数组 双指针 排序 👍 199 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双指针
 */
class Solution {
    public int[] exchange(int[] nums) {
        return solution1(nums);
    }

    /**
     * 双指针
     * 时间复杂度 O(n)
     * 空间复杂度 O(1)
     * #Tip
     * 在操作双指针时，除了判断外部大小关系，也需要判断内部的大小关系
     */
    public int[] solution1(int[] nums) {
        int i = 0;
        int j = nums.length - 1;
        int temp;
        while (i < j) {
            while (i < j && (nums[i] & 1) == 1) {
                i++;
            }
            while (i < j && (nums[j] & 1) == 0) {
                j--;
            }
            temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
        return nums;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
