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
// Related Topics 数组 分治 快速选择 排序 堆（优先队列） 👍 455 👎 0


import java.util.Comparator;
import java.util.PriorityQueue;

//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：小顶堆
 * 解法2：优先队列大顶堆
 * 解法3：快速排序
 *
 * 类似问题：获取第k小的数、只排序前k个小的数
 */
class Solution {
    public int[] getLeastNumbers(int[] arr, int k) {
        return solution3(arr, k);
    }

    /**
     * 原始小顶堆
     * 时间复杂度 O(nlog(n))
     * 空间复杂度 O(1)   这里其实改变了原数组
     * #思路
     * 构建一个小顶堆，然后遍历找到k个堆顶元素
     */
    public int[] solution1(int[] arr, int k) {
        int[] ans = new int[k];

        if (k == 0) {
            return ans;
        }

        buildMinHeap(arr);

        int len = arr.length - 1;

        int j = 0;
        for (int i = len; i >= arr.length - k; i--) {
            ans[j++] = arr[0];
            swap(arr, 0, i);
            minHeapify(arr, len, 0);
            len--;
        }

        return ans;
    }

    private void buildMinHeap(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            minHeapify(arr, n, i);
        }
    }

    private void minHeapify(int[] arr, int len, int parent) {
        while (true) {
            int minPos = parent;
            int leftChild = parent * 2 + 1;
            if (leftChild < len && arr[leftChild] < arr[minPos]) {
                minPos = leftChild;
            }

            int rightChild = parent * 2 + 2;
            if (rightChild < len && arr[rightChild] < arr[minPos]) {
                minPos = rightChild;
            }

            if (minPos == parent) {
                break;
            }

            swap(arr, minPos, parent);
            parent = minPos;
        }
    }

    private void swap(int[] arr, int p, int q) {
        int temp = arr[p];
        arr[p] = arr[q];
        arr[q] = temp;
    }

    /**
     * 优先队列大顶堆
     * 时间复杂度 O(nlog(k))
     * 空间复杂度 O(k)
     * #思路
     * 构建k个元素的大顶堆，然后将堆顶元素和剩下的元素比较，若更小，则移除堆顶元素加入剩下元素；
     */
    public int[] solution2(int[] arr, int k) {
        int[] ans = new int[k];
        if (k == 0) {
            return ans;
        }

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<Integer>(new Comparator<Integer>() {
            public int compare(Integer num1, Integer num2) {
                return num2 - num1;
            }
        });

        for (int i = 0; i < k; i++) {
            priorityQueue.offer(arr[i]);
        }

        for (int i = k; i < arr.length; i++) {
            if (arr[i] < priorityQueue.peek()) {
                priorityQueue.poll();
                priorityQueue.offer(arr[i]);
            }
        }


        for (int i = 0; i < k; i++) {
            ans[i] = priorityQueue.poll();
        }
        return ans;
    }

    /**
     * 快排思想
     * 时间复杂度 O(n)   这里的证明有点复杂
     * 空间复杂度 O(log(n))
     * #思路
     * 找到一个分区位置，分区左边都比他小，右边都比他大，然后判断是从左边还是右边继续向下执行；
     */
    public int[] solution3(int[] arr, int k) {
        int[] ans = new int[k];
        if (k == 0) {
            return ans;
        }

        quickSort(arr, 0, arr.length - 1, k);

        for (int i = 0; i < k; i++) {
            ans[i] = arr[i];
        }
        return ans;
    }

    private void quickSort(int[] arr, int p, int q, int k) {
        if (p >= q) {
            return;
        }

        int pivot = parition(arr, p, q);
        int pos = pivot - p + 1;
        if (pos == k) {
            return;
        } else if (pos > k) {
            quickSort(arr, p, pivot - 1, k);
        } else {
            quickSort(arr, pivot + 1, q, k - pos);      // 注意这里右边的处理，计算的是k-pos
        }
    }

    private int parition(int[] arr, int p, int q) {
        int num = arr[p];
        while (p < q) {
            while (p < q && arr[q] >= num) {
                q--;
            }
            arr[p] = arr[q];
            while (p < q && arr[p] <= num) {
                p++;
            }
            arr[q] = arr[p];
        }
        arr[p] = num;
        return p;
    }


}
//leetcode submit region end(Prohibit modification and deletion)
