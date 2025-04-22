package top.chitucao.summerframework.algorithm.bloomfilter;

/**
 * BloomFilter 是一个布隆过滤器（Bloom Filter）的实现类。
 * 布隆过滤器是一种空间效率高的概率数据结构，用于测试一个元素是否属于某个集合。
 * 它可能会产生误判（false positive），但不会漏判（false negative）。
 * 
 * @param <T> 过滤器中存储的元素类型。
 * @author chitucao(zhonggang.zhu)
 * @version Id: BloomFilter.java, v 0.1 2025-04-22 16:07 chitucao Exp $$
 */
public class BloomFilter<T> {

    private final int    bitSize;  // 二进制向量的长度(一共有多少个二进制位)。
    private final long[] bits;     // 二进制向量。
    private final int    hashSize; // 哈希函数的数量。

    /**
     * 构造一个新的布隆过滤器实例。
     * 根据预期插入的元素数量和允许的误判率计算位数组大小和哈希函数数量。
     *
     * @param n 预期插入的元素数量。
     * @param p 允许的最大误判率（范围为 (0, 1)）。
     * @throws IllegalArgumentException 如果 n <= 0 或 p 不在 (0, 1) 范围内，则抛出异常。
     */
    public BloomFilter(int n, double p) {
        if (n <= 0 || p <= 0 || p >= 1) {
            throw new IllegalArgumentException("wrong n or p");
        }

        double ln2 = Math.log(2);
        bitSize = (int) (-(n * Math.log(p)) / (ln2 * ln2)); // 计算二进制向量的长度。
        hashSize = (int) (bitSize * ln2 / n); // 计算哈希函数数量。
        bits = new long[(bitSize + Long.SIZE - 1) / Long.SIZE]; // bits数组的长度。
    }

    /**
     * 向布隆过滤器中添加一个元素。
     * 该方法会根据多个哈希函数计算元素对应的位置，并将这些位置的位设置为 1。
     * 如果某些位置的位已经被设置为 1，则返回 true 表示可能存在重复插入。
     *
     * @param value 要添加的元素。
     * @return 如果某些位置的位已经被设置为 1，则返回 true；否则返回 false。
     * @throws IllegalArgumentException 如果 value 为 null，则抛出异常。
     */
    public boolean put(T value) {
        nullCheck(value); // 检查 value 是否为 null。

        int hash1 = value.hashCode(); // 第一个哈希值。
        int hash2 = hash1 >>> 16; // 第二个哈希值（通过右移 16 位生成）。

        boolean result = false;
        for (int i = 1; i <= hashSize; i++) { // 根据哈希函数数量循环。
            int combinedHash = hash1 + (i * hash2); // 计算组合哈希值。
            if (combinedHash < 0) {
                combinedHash = ~combinedHash; // 如果哈希值为负数，取反以确保为正数。
            }
            int index = combinedHash % bitSize; // 计算位数组中的索引。
            if (set(index)) { // 设置索引对应的位。
                result = true;
            }
        }
        return result;
    }

    /**
     * 设置位数组中指定位置的位为 1。
     *
     * @param index 位数组中的索引。
     * @return 如果该位置的位原本为 0，则返回 true；否则返回 false。
     */
    private boolean set(int index) {
        long value = bits[index / Long.SIZE]; // 获取包含目标位的长整型值。
        int bitValue = 1 << (index % Long.SIZE); // 计算目标位的掩码。
        bits[index / Long.SIZE] = value | bitValue; // 将目标位设置为 1。
        return (value & bitValue) == 0; // 返回该位置的位是否原本为 0。
    }

    /**
     * 检查位数组中指定位置的位是否为 1。
     *
     * @param index 位数组中的索引。
     * @return 如果该位置的位为 1，则返回 true；否则返回 false。
     */
    private boolean get(int index) {
        long value = bits[index / Long.SIZE]; // 获取包含目标位的长整型值。
        return (value & (1L << (index % Long.SIZE))) != 0; // 检查目标位是否为 1。
    }

    /**
     * 检查输入值是否为 null。
     *
     * @param value 要检查的值。
     * @throws IllegalArgumentException 如果 value 为 null，则抛出异常。
     */
    private void nullCheck(T value) {
        if (value == null) {
            throw new IllegalArgumentException("value must not be null");
        }
    }
}
