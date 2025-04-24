//给定一个数组 A[0,1,…,n-1]，请构建一个数组 B[0,1,…,n-1]，其中 B[i] 的值是数组 A 中除了下标 i 以外的元素的积, 即 B[
//i]=A[0]×A[1]×…×A[i-1]×A[i+1]×…×A[n-1]。不能使用除法。 
//
// 
//
// 示例: 
//
// 
//输入: [1,2,3,4,5]
//输出: [120,60,40,30,24] 
//
// 
//
// 提示： 
//
// 
// 所有元素乘积之和不会溢出 32 位整数 
// a.length <= 100000 
// 
// Related Topics 数组 前缀和 👍 202 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：上三角和下三角乘法
 */
class Solution {
    public int[] constructArr(int[] a) {
        return solution1(a);
    }

    /**
     * 上三角和下三角乘法
     * 时间复杂度 O(n)   两次遍历
     * 空间复杂度 O(1)
     * #思路
     * 1.先计算下三角b[];
     * 2.然后累计temp计算上三角b[];
     */
    public int[] solution1(int[] a) {
        int len = a.length;
        if (a == null || len == 0) {
            return new int[0];
        }
        int[] b = new int[len];
        b[0] = 1;
        int temp = 1;
        for (int i = 1; i < len; i++) {
            b[i] = b[i - 1] * a[i - 1];
        }
        for (int i = len - 2; i >= 0; i--) {
            temp *= a[i + 1];
            b[i] *= temp;
        }
        return b;
    }
}
//leetcode submit region end(Prohibit modification and deletion)
