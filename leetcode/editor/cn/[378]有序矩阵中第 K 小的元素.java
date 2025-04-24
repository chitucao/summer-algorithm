//给你一个 n x n 矩阵 matrix ，其中每行和每列元素均按升序排序，找到矩阵中第 k 小的元素。 请注意，它是 排序后 的第 k 小元素，而不是第 
//k 个 不同 的元素。 
//
// 你必须找到一个内存复杂度优于 O(n²) 的解决方案。 
//
// 
//
// 示例 1： 
//
// 
//输入：matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
//输出：13
//解释：矩阵中的元素为 [1,5,9,10,11,12,13,13,15]，第 8 小元素是 13
// 
//
// 示例 2： 
//
// 
//输入：matrix = [[-5]], k = 1
//输出：-5
// 
//
// 
//
// 提示： 
//
// 
// n == matrix.length 
// n == matrix[i].length 
// 1 <= n <= 300 
// -10⁹ <= matrix[i][j] <= 10⁹ 
// 题目数据 保证 matrix 中的所有行和列都按 非递减顺序 排列 
// 1 <= k <= n² 
// 
//
// 
//
// 进阶： 
//
// 
// 你能否用一个恒定的内存(即 O(1) 内存复杂度)来解决这个问题? 
// 你能在 O(n) 的时间复杂度下解决这个问题吗?这个方法对于面试来说可能太超前了，但是你会发现阅读这篇文章（ this paper ）很有趣。 
// 
//
// Related Topics 数组 二分查找 矩阵 排序 堆（优先队列） 👍 894 👎 0


//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        return solution0(matrix, k);
    }

    /**
     * 二分查找
     * 时间复杂度 O(nlog(r-l))   二分查找的时间复杂度是log(r-l)，每次统计元素的时间复杂度是（0~m+n）
     * 空间复杂度 O(1)
     * <p>
     * #思路
     * 1.临界值是matrix[0][0] 和matrix[m-1][n-1]
     * 2.l < r
     * 3.num >= mid,r = mid
     * 4.最后取得是l
     */
    public int solution1(int[][] matrix, int k) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return -1;
        }

        int m = matrix.length;
        int n = matrix[0].length;

        int l = matrix[0][0];
        int r = matrix[m - 1][n - 1];

        while (l < r) {
            int mid = l + (r - l) / 2;
            if (check(matrix, mid, k)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check(int[][] matrix, int mid, int k) {
        int m = matrix.length;
        int n = matrix[0].length;
        int i = m - 1;
        int j = 0;
        int num = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= mid) {  // 注意这里是<=
                num += i + 1;
                j++;
            } else {
                i--;
            }
        }
        return num >= k;    // 注意这里是>=
    }

    public int solution0(int[][] matrix, int k) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int m = matrix.length;
        int n = matrix[0].length;
        int l = matrix[0][0];
        int r = matrix[m - 1][n - 1];

        while (l < r) {
            int mid = l + (r - l) / 2;
            if (check0(matrix, mid, k)) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        return l;
    }

    private boolean check0(int[][] matrix, int mid, int k) {
        int m = matrix.length;
        int n = matrix[0].length;

        int i = m - 1;
        int j = 0;

        int sum = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= mid) {
                sum += i + 1;
                j++;
            } else {
                i--;
            }
        }
        return sum >= k;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
