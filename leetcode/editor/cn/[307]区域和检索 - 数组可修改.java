//给你一个数组 nums ，请你完成两类查询。 
//
// 
// 其中一类查询要求 更新 数组 nums 下标对应的值 
// 另一类查询要求返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元素的 和 ，其中 left <= right 
// 
//
// 实现 NumArray 类： 
//
// 
// NumArray(int[] nums) 用整数数组 nums 初始化对象 
// void update(int index, int val) 将 nums[index] 的值 更新 为 val 
// int sumRange(int left, int right) 返回数组 nums 中索引 left 和索引 right 之间（ 包含 ）的nums元
//素的 和 （即，nums[left] + nums[left + 1], ..., nums[right]） 
// 
//
// 
//
// 示例 1： 
//
// 
//输入：
//["NumArray", "sumRange", "update", "sumRange"]
//[[[1, 3, 5]], [0, 2], [1, 2], [0, 2]]
//输出：
//[null, 9, null, 8]
//
//解释：
//NumArray numArray = new NumArray([1, 3, 5]);
//numArray.sumRange(0, 2); // 返回 1 + 3 + 5 = 9
//numArray.update(1, 2);   // nums = [1,2,5]
//numArray.sumRange(0, 2); // 返回 1 + 2 + 5 = 8
// 
//
// 
//
// 提示： 
//
// 
// 1 <= nums.length <= 3 * 10⁴ 
// -100 <= nums[i] <= 100 
// 0 <= index < nums.length 
// -100 <= val <= 100 
// 0 <= left <= right < nums.length 
// 调用 update 和 sumRange 方法次数不大于 3 * 10⁴ 
// 
//
// Related Topics 设计 树状数组 线段树 数组 👍 535 👎 0


//leetcode submit region begin(Prohibit modification and deletion)

/**
 * 解法1：线段树
 * 解法2：分块处理
 * 解法3：树状数组
 */
class NumArray {

//    public NumArray(int[] nums) {
//
//    }
//
//    public void update(int index, int val) {
//
//    }
//
//    public int sumRange(int left, int right) {
//
//    }

    /**
     * 线段树
     * 构造时间复杂度 O(n)
     * update时间复杂度 O(log(n))
     * sumRange时间复杂度 O(log(n))
     * 空间复杂度 O(n)
     */
//    private int[] tree;
//    private int[] data;
//
//    public NumArray(int[] nums) {
//        this.data = nums;
//        this.tree = new int[4 * data.length];
//        buildSegmentTree(0, 0, data.length - 1);
//        System.out.println("build success");
//    }
//
//    public void update(int index, int val) {
//        update(0, 0, data.length - 1, index, val);
//        System.out.println("update success");
//    }
//
//    public int sumRange(int left, int right) {
//        return sumRange(0, 0, data.length - 1, left, right);
//    }
//
//    private int sumRange(int treeIndex, int l, int r, int left, int right) {
//        if (left == l && right == r) {
//            return tree[treeIndex];
//        }
//
//        int mid = l + (r - l) / 2;
//        int leftTreeIndex = leftChild(treeIndex);
//        int rightTreeIndex = rightChild(treeIndex);
//        if (left >= mid + 1) {
//            return sumRange(rightTreeIndex, mid + 1, r, left, right);
//        } else if (right <= mid) {
//            return sumRange(leftTreeIndex, l, mid, left, right);
//        }
//
//        int leftResult = sumRange(leftTreeIndex, l, mid, left, mid);
//        int rightResult = sumRange(rightTreeIndex, mid + 1, r, mid + 1, right);
//        return leftResult + rightResult;
//    }
//
//    private void update(int treeIndex, int l, int r, int index, int val) {
//        if (l == r) {
//            tree[treeIndex] = val;
//            return;
//        }
//
//        int mid = l + (r - l) / 2;
//        int leftTreeIndex = leftChild(treeIndex);
//        int rightTreeIndex = rightChild(treeIndex);
//
//        if (index >= mid + 1) {
//            update(rightTreeIndex, mid + 1, r, index, val);
//        } else {
//            update(leftTreeIndex, l, mid, index, val);
//        }
//
//        tree[treeIndex] = tree[leftTreeIndex] + tree[rightTreeIndex];
//    }
//
//    private void buildSegmentTree(int treeIndex, int l, int r) {
//        if (l == r) {
//            tree[treeIndex] = data[l];
//            return;
//        }
//        int leftTreeIndex = leftChild(treeIndex);
//        int rightTreeIndex = rightChild(treeIndex);
//        int mid = l + (r - l) / 2;
//
//        buildSegmentTree(leftTreeIndex, l, mid);
//        buildSegmentTree(rightTreeIndex, mid + 1, r);
//
//        tree[treeIndex] = tree[leftTreeIndex] + tree[rightTreeIndex];
//    }
//
//    private int leftChild(int index) {
//        return 2 * index + 1;
//    }
//
//    private int rightChild(int index) {
//        return 2 * index + 2;
//    }

//    private int[] nums;
//    private int size;
//    private int[] sums;
//
//    /**
//     * 分块处理
//     * 构造时间复杂度 O(n)
//     * update时间复杂度 O(1)
//     * sumRange时间复杂度 O(sqrtn)   最多遍历两个块和sum数组
//     * 空间复杂度 O(n)
//     * #思路
//     * 1.将数组拆分成sqrtn个部分，将时间复杂度降低到块的级别；
//     * 定义一个sum数组存储块元素的和，在计算区间和时分别计算所属块元素的总和 以及 之间相隔块的总和；
//     */
//    public NumArray(int[] nums) {
//        this.nums = nums;
//        int n = nums.length;
//        size = (int) Math.sqrt(n);
//        int sumLen = (n + size - 1) / size;
//        sums = new int[sumLen];
//        for (int i = 0; i < n; i++) {
//            sums[i / size] += nums[i];
//        }
//    }
//
//    public void update(int index, int val) {
//        sums[index / size] += val - nums[index];    // 这里注意顺序，先减去旧的再赋值
//        nums[index] = val;
//    }
//
//    public int sumRange(int left, int right) {
//        int b1 = left / size;
//        int i1 = left % size;
//        int b2 = right / size;
//        int i2 = right % size;
//
//        if (b1 == b2) {
//            int sum = 0;
//            for (int i = i1; i <= i2; i++) {
//                sum += nums[b1 * size + i];
//            }
//            return sum;
//        }
//
//        int sum1 = 0;
//        for (int i = i1; i < size; i++) {
//            sum1 += nums[b1 * size + i];
//        }
//
//        int sum2 = 0;
//        for (int i = 0; i <= i2; i++) {
//            sum2 += nums[b2 * size + i];
//        }
//
//        int sum3 = 0;
//        for (int i = b1 + 1; i < b2; i++) {
//            sum3 += sums[i];
//        }
//
//        return sum1 + sum2 + sum3;
//    }

    /**
     * 树状数组
     * 构造时间复杂度 O(nlog(n))
     * update时间复杂度 O(log(n))
     * sumRange时间复杂度 O(log(n))
     * 空间复杂度 O(n)
     */
    private int[] nums;
    private int[] tree;

    public NumArray(int[] nums) {
        this.nums = nums;
        this.tree = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            add(i + 1, nums[i]);
        }
    }

    public void update(int index, int val) {
        add(index + 1, val - nums[index]);
        nums[index] = val;
    }

    public int sumRange(int left, int right) {
        return prefixSum(right + 1) - prefixSum(left);
    }

    private void add(int index, int val) {
        while (index < tree.length) {
            tree[index] += val;
            index += lowBit(index);
        }
    }

    private int lowBit(int x) {
        return x & -x;
    }

    private int prefixSum(int index) {
        int sum = 0;
        while (index > 0) {
            sum += tree[index];
            index -= lowBit(index);
        }
        return sum;
    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * obj.update(index,val);
 * int param_2 = obj.sumRange(left,right);
 */
//leetcode submit region end(Prohibit modification and deletion)
