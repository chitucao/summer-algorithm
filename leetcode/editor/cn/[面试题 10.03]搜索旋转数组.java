//搜索旋转数组。给定一个排序后的数组，包含n个整数，但这个数组已被旋转过很多次了，次数不详。请编写代码找出数组中的某个元素，假设数组元素原先是按升序排列的。若
//有多个相同元素，返回索引值最小的一个。 
//
// 示例1: 
//
//  输入: arr = [15, 16, 19, 20, 25, 1, 3, 4, 5, 7, 10, 14], target = 5
// 输出: 8（元素5在该数组中的索引）
// 
//
// 示例2: 
//
//  输入：arr = [15, 16, 19, 20, 25, 1, 3, 4, 5, 7, 10, 14], target = 11
// 输出：-1 （没有找到）
// 
//
// 提示: 
//
// 
// arr 长度范围在[1, 1000000]之间 
// 
//
// Related Topics 数组 二分查找 👍 115 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：二分查找
 */
class Solution {
    public int search(int[] arr, int target) {
        return solution1(arr, target);
    }

    /**
     * 二分查找
     * 时间复杂度 O(logn)
     * 空间复杂度 O(1)
     */
    public int solution1(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        if (right == -1) {
            return -1;
        }

        while (left < right) {              // 终止条件是left == right
            int mid = left + (right - left) / 2;
            if (arr[left] < arr[mid]) {     // 左边升序
                if (arr[left] <= target && target <= arr[mid]) {     // 在左边区间
                    right = mid;
                } else {
                    left = mid + 1;                                 // 在右边区间
                }
            } else if (arr[left] > arr[mid]) {      // 左边非升序
                if (arr[left] <= target || target <= arr[mid]) {    // 在左边区间
                    right = mid;
                } else {
                    left = mid + 1;
                }
            } else {
                if (arr[left] != target) {
                    left++;
                } else {
                    right = left;
                }
            }
        }
        return arr[left] == target ? left : -1;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
