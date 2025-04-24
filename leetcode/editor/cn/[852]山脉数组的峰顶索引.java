//给定一个长度为 n 的整数 山脉 数组 arr ，其中的值递增到一个 峰值元素 然后递减。
//
// 返回峰值元素的下标。
//
// 你必须设计并实现时间复杂度为 O(log(n)) 的解决方案。
//
//
//
// 示例 1：
//
//
//输入：arr = [0,1,0]
//输出：1
//
//
// 示例 2：
//
//
//输入：arr = [0,2,1,0]
//输出：1
//
//
// 示例 3：
//
//
//输入：arr = [0,10,5,2]
//输出：1
//
//
//
//
// 提示：
//
//
// 3 <= arr.length <= 10⁵
// 0 <= arr[i] <= 10⁶
// 题目数据 保证 arr 是一个山脉数组
//
//
// Related Topics 数组 二分查找 👍 401 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
/**
 * 解法1：二分查找
 * 类似 162
 */
class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        return solution1(arr);
    }

    /**
     * 二分查找
     * 时间复杂度 O(logn)
     * 空间复杂度 O(1)
     */
    public int solution1(int[] arr) {
        int l = 0;
        int r = arr.length - 1;
        while (l < r) {
            int mid = l + (r - l) / 2;
            // mid和mid+1比
            if(arr[mid] > arr[mid + 1]){
                r = mid;
            }else{
                l = mid + 1;
            }
        }
        // 注意这里的判断，r才是大的那个，l是左边那个，所有返回r
        return r;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
