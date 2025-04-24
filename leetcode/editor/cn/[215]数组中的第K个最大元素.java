//给定整数数组 nums 和整数 k，请返回数组中第 k 个最大的元素。
//
// 请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。
//
//
//
// 示例 1:
//
//
//输入: [3,2,1,5,6,4] 和 k = 2
//输出: 5
//
//
// 示例 2:
//
//
//输入: [3,2,3,1,2,4,5,5,6] 和 k = 4
//输出: 4
//
//
//
// 提示：
//
//
// 1 <= k <= nums.length <= 10⁴
// -10⁴ <= nums[i] <= 10⁴
//
// Related Topics 数组 分治 快速选择 排序 堆（优先队列） 👍 1345 👎 0


import java.nio.channels.Pipe;
import java.util.Arrays;

/**
 * 解法1：递归快排
 * 解法2：堆排序
 * <p>
 * 类似问题：获得前k大的数、只排序后k个大的数
 */
//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int findKthLargest(int[] nums, int k) {
        return solution0(nums, k);
    }

    /**
     * 基于快排的选择思想
     * 时间复杂度 O(n)
     * 空间复杂度 O(log(n))
     * #思路
     * 1.随机选择一个分区，返回分区索引；
     * 2.比较分区索引的位置在期望元素的左边还是右边，再次做分区操作；
     * 第K大的的数不需要判断区间
     */
    public int solution1(int[] nums, int k) {
        if (nums.length == 1) {
            return nums[0];
        }
        return findKth(nums, 0, nums.length - 1, k);
    }

    private int findKth(int[] nums, int p, int q, int k) {
        int pivot = partition(nums, p, q);
        if (pivot == nums.length - k) {     // 因为右边，nums.length固定不变，所以不需要再额外减去左边
            return nums[pivot];
        } else {
            return pivot > nums.length - k ? findKth(nums, p, pivot - 1, k) : findKth(nums, pivot + 1, q, k);
        }
    }

    public int partition(int[] arr, int p, int q) {
        int pivot = arr[p];
        while (p < q) { // 注意这里是小于
            while (p < q && arr[q] >= pivot) {  // 注意这里是大于等于
                q--;
            }
            arr[p] = arr[q];
            while (p < q && arr[p] <= pivot) {
                p++;
            }
            arr[q] = arr[p];
        }
        arr[p] = pivot;
        return p;
    }


    /**
     * 堆排序思想
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))
     * #思路
     * 堆排序是从大到小放到元素末尾
     */
    public int solution2(int[] nums, int k) {
        buildMaxHeap(nums);

        int tail = nums.length - 1;
        for (int i = 0; i < k - 1; ++i) {  // i仅用于次数，第一大直接返回nums[0]，第k大还需要交换k-1次
            swap(nums, 0, tail);
            maxHeapify(nums, tail, 0);
            tail--;
        }
        return nums[0];

    }

    private void buildMaxHeap(int[] nums) {
        int n = nums.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            maxHeapify(nums, n, i);
        }
    }

    private void maxHeapify(int[] nums, int n, int parent) {
        while (true) {
            int maxPos = parent;
            int leftChild = 2 * parent + 1;
            if (leftChild < n && nums[leftChild] > nums[maxPos]) {
                maxPos = leftChild;
            }
            int rightChild = 2 * parent + 2;
            if (rightChild < n && nums[rightChild] > nums[maxPos]) {
                maxPos = rightChild;
            }

            if (parent == maxPos) {
                break;
            }
            swap(nums, parent, maxPos);
            parent = maxPos;
        }
    }

    // 交换两个元素的位置
    private void swap(int[] arr, int p, int q) {
        int temp = arr[q];
        arr[q] = arr[p];
        arr[p] = temp;
    }


    public int solution0(int[] nums, int k) {
        return quickSort(nums, 0, nums.length - 1, k);
    }

    private int quickSort(int[] nums, int l, int r, int k) {
        int pivot = partition(nums, l, r);
        if (pivot == nums.length - k) {
            return nums[pivot];
        } else {
            return pivot > nums.length - k ? quickSort(nums, l, pivot - 1, k) : quickSort(nums, pivot + 1, r, k);
        }
    }

    private void buildMaxHeap0(int[] nums) {
        int n = nums.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            maxheapify0(nums, n, i);
        }
    }

    private void maxheapify0(int[] nums, int n, int p) {
        while (true) {
            int max = p;
            int l = p * 2 + 1;
            if (l < n && nums[l] > nums[max]) {
                max = l;
            }
            int r = p * 2 + 2;
            if (r < n && nums[r] > nums[max]) {
                max = r;
            }

            if (max == p) {
                break;
            }
            swap(nums, p, max);
            p = max;
        }
    }
}
//leetcode submit region end(Prohibit modification and deletion)
