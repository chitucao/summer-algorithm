//在数组中的两个数字，如果前面一个数字大于后面的数字，则这两个数字组成一个逆序对。输入一个数组，求出这个数组中的逆序对的总数。
//
//
//
// 示例 1:
//
// 输入: [7,5,6,4]
//输出: 5
//
//
//
// 限制：
//
// 0 <= 数组长度 <= 50000
// Related Topics 树状数组 线段树 数组 二分查找 分治 有序集合 归并排序 👍 634 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：双重遍历
 * 解法2：归并排序
 */
class Solution {
    public int reversePairs(int[] nums) {
        return solution0(nums);
    }

    /**
     * 双重遍历
     * 时间复杂度 O(n^2)
     * 空间复杂度 O(1)
     */
    public int solution1(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] > nums[j]) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * 归并排序
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))
     * #思路
     * 并操作中统计次数，记录temp数组，
     * 一共四种情况，使用temp记录原始数据，然后在
     * 1.l或者r坐标越界，直接
     */
    public int solution2(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return 0;
        }

        int[] temp = new int[nums.length];
        return mergeSort(nums, 0, nums.length - 1, temp);
    }

    private int mergeSort(int[] nums, int l, int r, int[] temp) {
        if (l >= r) {
            return 0;
        }

        int mid = l + ((r - l) >> 1);
        int leftCount = mergeSort(nums, l, mid, temp);
        int rightCount = mergeSort(nums, mid + 1, r, temp);
        if (nums[mid] <= nums[mid + 1]) {
            return leftCount + rightCount;
        }
        int crossCount = mergeAndCount(nums, l, mid, r, temp);
        return leftCount + rightCount + crossCount;
    }

    private int mergeAndCount(int[] nums, int l, int mid, int r, int[] temp) {
        for (int i = l; i <= r; i++) {
            temp[i] = nums[i];
        }

        int i = l;
        int j = mid + 1; // 起始边界

        int count = 0;
        for (int k = l; k <= r; k++) {
            if (i == mid + 1) { // i越界
                nums[k] = temp[j++];
            } else if (j == r + 1) {
                nums[k] = temp[i++]; // j越界
            } else if (temp[i] <= temp[j]) { // 注意这里是<=
                nums[k] = temp[i++]; // 说明i位置的元素比j小，i后移
            } else {
                nums[k] = nums[j++];
                count = count + mid - i + 1; // 右坐标加入一个比左坐标小的元素时，说明左边数组i~mid的元素都比右边的j大，j后移
            }
        }
        return count;
    }

    public int solution0(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int n = nums.length;
        int[] temp = new int[n];
        return mergeSort0(nums, 0, n - 1, temp);
    }

    private int mergeSort0(int[] nums, int l, int r, int[] temp) {
        if (l >= r) {
            return 0;
        }

        int mid = l + (r - l) >> 1;

        int left = mergeSort0(nums, l, mid, temp);
        int right = mergeSort0(nums, mid + 1, r, temp);
        if (nums[mid] <= nums[mid + 1]) {
            return left + right;
        }

        int crossCount = mergeAndCount0(nums, l, mid, r, temp);

    }

    private int mergeAndCount0(int[] nums, int l, int mid, int r, int[] temp) {
        for (int i = l; i <= r; i++) {
            temp[i] = nums[i];
        }

        int i = l;
        int j = mid + 1;
        int count = 0;

        for (int k = l; k <= r k++) {
            if(i == mid +1){
                nums[k] = temp[j++];
            }else if (j == r+1){
                nums[k] = temp[i++];
            }else if(nums[i] <= nums[j]){
                nums[k] == temp[i++];
            }else{
                nums[k] = temp[j++];
            }
            count += mid -i + 1;
        }
        return count;
    }

}
//leetcode submit region end(Prohibit modification and deletion)
