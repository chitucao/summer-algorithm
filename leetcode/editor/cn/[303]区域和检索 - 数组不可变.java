//给定一个整数数组 nums，求出数组从索引 i 到 j（i ≤ j）范围内元素的总和，包含 i、j 两点。 
//
// 
// 
// 实现 NumArray 类： 
//
// 
// NumArray(int[] nums) 使用数组 nums 初始化对象 
// int sumRange(int i, int j) 返回数组 nums 从索引 i 到 j（i ≤ j）范围内元素的总和，包含 i、j 两点（也就是 
//sum(nums[i], nums[i + 1], ... , nums[j])） 
// 
//
// 
//
// 示例： 
//
// 
//输入：
//["NumArray", "sumRange", "sumRange", "sumRange"]
//[[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
//输出：
//[null, 1, -1, -3]
//
//解释：
//NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
//numArray.sumRange(0, 2); // return 1 ((-2) + 0 + 3)
//numArray.sumRange(2, 5); // return -1 (3 + (-5) + 2 + (-1)) 
//numArray.sumRange(0, 5); // return -3 ((-2) + 0 + 3 + (-5) + 2 + (-1))
// 
//
// 
//
// 提示： 
//
// 
// 0 <= nums.length <= 10⁴ 
// -10⁵ <= nums[i] <= 10⁵ 
// 0 <= i <= j < nums.length 
// 最多调用 10⁴ 次 sumRange 方法 
// 
// 
// 
// Related Topics 设计 数组 前缀和 👍 374 👎 0

//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：线段树
 * 解法2：前缀和
 */
class NumArray {

    interface Merger<E> {
        E merge(E a, E b);
    }

    class SegmentTree<E> {

        // 树的数据
        private E[] tree;
        // 原始数据
        private E[] data;
        // 树的数据创建逻辑
        private Merger<E> merger;

        @SuppressWarnings({"unchecked", "ManualArrayCopy"})
        public SegmentTree(E[] arr, Merger<E> merger) {
            this.merger = merger;
            data = (E[]) new Object[arr.length];
            for (int i = 0; i < arr.length; i++) {
                data[i] = arr[i];
            }
            tree = (E[]) new Object[4 * arr.length];
            buildSegmentTree(0, 0, arr.length - 1);
        }

        // 在treeIndex的位置创建表示区间[l...r]的线段树
        private void buildSegmentTree(int treeIndex, int l, int r) {
            // 递归终止条件，切割至左右孩子相等
            if (l == r) {
                tree[treeIndex] = data[l];
                return;
            }
            int leftTreeIndex = leftChild(treeIndex);
            int rightTreeeIndex = rightChild(treeIndex);

            // 分别构建左右两个孩子树
            int mid = l + (r - l) / 2;
            buildSegmentTree(leftTreeIndex, l, mid);
            buildSegmentTree(rightTreeeIndex, mid + 1, r);

            // 对当前节点的值应用merger操作
            tree[treeIndex] = merger.merge(tree[leftTreeIndex], tree[rightTreeeIndex]);
        }

        public int getSize() {
            return data.length;
        }

        public E get(int index) {
            if (index < 0 || index > data.length) {
                throw new IllegalArgumentException("index is illegal");
            }
            return data[index];
        }

        public E query(int queryL, int queryR) {
            if (queryL < 0 || queryL >= data.length || queryR < 0 || queryR >= data.length || queryL > queryR) {
                throw new IllegalArgumentException("index is illegal!");
            }
            return query(0, 0, data.length - 1, queryL, queryR);
        }

        // 在以treeIndex为根的线段树中[l...r]的范围里，搜索区间[queryL...queryR]的值
        private E query(int treeIndex, int l, int r, int queryL, int queryR) {
            // 递归终止条件1（提前终止）
            if (l == queryL && r == queryR) {
                return tree[treeIndex];
            }

            // 在以treeIndex为根的线段树中[l...r]的范围里，搜索区间[queryL...queryR]的值
            int mid = l + (r - l) / 2;
            int leftTreeIndex = leftChild(treeIndex);
            int rightTreeIndex = rightChild(treeIndex);

            // 提前终止条件
            if (queryL >= mid + 1) {
                return query(rightTreeIndex, mid + 1, r, queryL, queryR);
            } else if (queryR <= mid) {
                return query(leftTreeIndex, l, mid, queryL, queryR);
            }

            E leftResult = query(leftTreeIndex, l, mid, queryL, mid);
            E rightResult = query(rightTreeIndex, mid + 1, r, mid + 1, queryR);
            return merger.merge(leftResult, rightResult);
        }


        // 返回一个节点的左孩子索引
        private int leftChild(int index) {
            return 2 * index + 1;
        }

        // 返回一个节点的右孩子索引
        private int rightChild(int index) {
            return 2 * index + 2;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < tree.length; i++) {
                if (tree[i] != null) {
                    sb.append(tree[i]);
                } else {
                    sb.append("null");
                }
                if (i != tree.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append(']');
            return sb.toString();
        }

    }

    private SegmentTree<Integer> segTree;

    private int[] sum;

    public NumArray(int[] nums) {
//        solution1a(nums);
        solution2a(nums);
    }

    public int sumRange(int left, int right) {
//        return solution1b(left, right);
        return solution2b(left, right);
    }


    /**
     * 线段树 步骤1
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 主要是构建一个线段树
     */
    private void solution1a(int[] nums) {
        if (nums.length > 0) {
            // 新建一个数组来接收
            Integer[] arr = new Integer[nums.length];
            for (int i = 0; i < nums.length; i++) {
                arr[i] = nums[i];
            }
            this.segTree = new SegmentTree<>(arr, (a, b) -> a + b);
        }
    }

    /**
     * 线段树 步骤2
     * 时间复杂度 O(log(n))
     * 空间复杂度 O(n)
     * #思路
     * 分治的思想
     */
    private int solution1b(int left, int right) {
        if (segTree == null) {
            throw new IllegalArgumentException("segTree is null!");
        }
        return this.segTree.query(left, right);
    }

    /**
     * 前缀和 步骤1
     * 时间复杂度 O(n)
     * 空间复杂度 O(n)
     * #思路
     * 定义一个额外数组，记录从0到当前元素的数据和
     */
    private void solution2a(int[] nums) {
        int n = nums.length;
        sum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            sum[i + 1] = sum[i] + nums[i];
        }
    }

    /**
     * 前缀和 步骤2
     * 时间复杂度 O(1)
     * 空间复杂度 O(n)
     * #思路
     * 定义一个额外数组，记录从0到当前元素的数据和
     */
    private int solution2b(int left, int right) {
        return sum[right + 1] - sum[left];
    }

}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */
//leetcode submit region end(Prohibit modification and deletion)
