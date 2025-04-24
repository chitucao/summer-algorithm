//输入整数数组 arr ，找出其中最小的 k 个数。例如，输入4、5、1、6、2、7、3、8这8个数字，则最小的4个数字是1、2、3、4。
//
//
//
// 示例 1：
//
// 输入：arr = [3,2,1], k = 2
//输出：[1,2] 或者 [2,1]
//
//
// 示例 2：
//
// 输入：arr = [0,1,2,1], k = 1
//输出：[0]
//
//
//
// 限制：
//
//
// 0 <= k <= arr.length <= 10000
// 0 <= arr[i] <= 10000
//
// Related Topics 数组 分治 快速选择 排序 堆（优先队列） 👍 377 👎 0


import java.util.*;

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：排序
 * 解法2：优先队列（自定义大顶堆）
 * 解法3：快排
 */
class Solution {
    public int[] getLeastNumbers(int[] arr, int k) {
        return solution0(arr, k);
    }

    /**
     * 排序
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(log(n))
     */
    public int[] solution1(int[] arr, int k) {
        int[] res = new int[k];
        Arrays.sort(arr);
        for (int i = 0; i < k; i++) {
            res[i] = arr[i];
        }
        return res;
    }

    /**
     * 优先队列
     * 时间复杂度 O(nlog(k))
     * 空间复杂度 O(k)
     * #思路
     * 1.构建大顶堆优先队列；
     * 2.先放入k个元素，然后剩下的k个元素选择小的插入
     */
    public int[] solution2(int[] arr, int k) {
        int[] res = new int[k];
        if (k == 0) {
            return res;
        }
        PriorityQueue<Integer> queue = new PriorityQueue<>((x, y) -> y - x);

        for (int i = 0; i < arr.length; i++) {
            if (i < k) {
                queue.offer(arr[i]);
            } else {
                if (queue.peek() > arr[i]) {
                    queue.poll();
                    queue.offer(arr[i]);
                }
            }
        }
        for (int i = 0; i < k; i++) {
            res[i] = queue.poll();
        }
        return res;
    }

    /**
     * 快排
     * 时间复杂度 O(n)   听说证明过程很复杂？
     * 空间复杂度 O(n)
     * #思路
     * 1.快排区间左边的元素都小于该元素，右边的元素都大于该元素；
     * 2.判断快排区间是在k的左边还是右边，然后缩减区间范围，直至pivot和k相等；
     * 最小的k个数需要判断区间，落在右区间时，注意k需要减去左边区间的数量
     */
    public int[] solution3(int[] arr, int k) {
        randomSelected(arr, 0, arr.length - 1, k);
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = arr[i];
        }
        return res;
    }

    private void randomSelected(int[] arr, int l, int r, int k) {
        if (l >= r) {
            return;
        }
        int pivot = randomPartition(arr, l, r);
        int count = pivot - l + 1;    // 因为是和l比较，所以下面右侧的时候需要减去当前左边的·count部分
        if (count == k) {
            return;
        } else if (count > k) {
            randomSelected(arr, l, pivot - 1, k);
        } else {
            randomSelected(arr, pivot + 1, r, k - count); // 注意这里的在右边找的话只需要再找k-count个
        }
    }

    private int randomPartition(int[] arr, int l, int r) {
        int i = new Random().nextInt(r - l + 1) + l;
        swap(arr, r, i); // 这里交换是因为下面的分区用的是r节点
        return partition(arr, l, r);
    }

    private int partition(int[] arr, int l, int r) {
        int pivot = arr[r];
        int i = l;
        for (int j = l; j < r; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, r);
        return i;
    }

    private void swap(int[] arr, int l, int r) {
        int temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;
    }

    public int[] solution0(int[] arr, int k) {
        quickSort(arr, 0, arr.length - 1, k);
        return Arrays.copyOfRange(arr, 0, k);
    }

    private void quickSort(int[] arr, int l, int r, int k) {
        if (l >= r) {
            return;
        }
        int pivot = partition(arr, l, r);
        if (pivot > k) {
            quickSort(arr, l, pivot - 1, k);
        } else if (pivot < k) {
            quickSort(arr, pivot + 1, r, k);
        } else {
            return;
        }
    }

}
//leetcode submit region end(Prohibit modification and deletion)
