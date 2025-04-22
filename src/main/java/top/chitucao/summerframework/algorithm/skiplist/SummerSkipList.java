package top.chitucao.summerframework.algorithm.skiplist;

import java.util.Comparator;

/**
 * SummerSkipList 是一个跳表（Skip List）的实现类。
 * 跳表是一种基于概率的数据结构，用于高效地实现有序集合的操作，如插入、删除和查找。
 * 它通过多层链表结构减少查找时间复杂度，类似于平衡树但实现更简单。
 *
 * @param <K> 键的类型，必须是可比较的或提供比较器。
 * @param <V> 值的类型。
 * @author chitucao(zhonggang.zhu)
 * @version Id: SummerSkipList.java, v 0.1 2025-04-22 16:21 chitucao Exp $$
 */
public class SummerSkipList<K, V> implements SkipList<K, V> {

    public static final int     MAX_LEVEL = 32;   // 跳表的最大层数。
    public static final double  P         = 0.25; // 随机提升层数的概率。

    private final Node<K, V>    first;            // 跳表的头节点。
    private int                 size;             // 跳表中元素的数量。
    private int                 level;            // 当前跳表的最大层数。
    private final Comparator<K> comparator;       // 键的比较器。

    /**
     * 构造一个新的跳表实例，使用默认比较器。
     */
    public SummerSkipList() {
        this(null);
    }

    /**
     * 构造一个新的跳表实例，指定键的比较器。
     *
     * @param comparator 键的比较器。如果为 null，则键必须实现 Comparable 接口。
     */
    public SummerSkipList(Comparator<K> comparator) {
        this.comparator = comparator;
        this.first = new Node<>(null, null, MAX_LEVEL); // 初始化头节点。
    }

    /**
     * 获取跳表中元素的数量。
     *
     * @return 跳表中元素的数量。
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * 判断跳表是否为空。
     *
     * @return 如果跳表为空，返回 true；否则返回 false。
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 根据键获取对应的值。
     *
     * @param key 要查找的键。
     * @return 如果键存在，返回对应的值；否则返回 null。
     * @throws IllegalArgumentException 如果 key 为 null，则抛出异常。
     */
    @Override
    public V get(K key) {
        keyCheck(key); // 检查 key 是否为 null。
        Node<K, V> node = first;

        for (int i = level - 1; i >= 0; i--) { // 从最高层开始逐层查找。
            int cmp = -1;
            while (node.nexts[i] != null && (cmp = compare(key, node.nexts[i].key)) > 0) { // 比较同一层，node是比查找元素小的那个最大节点，next[i]大于或者等于要查找的节点
                node = node.nexts[i]; // 移动到下一个节点。
            }
            if (cmp == 0) { // 如果找到匹配的键，返回对应的值。
                return node.nexts[i].value;
            }
        }
        return null; // 如果未找到匹配的键，返回 null。
    }

    /**
     * 向跳表中插入或更新键值对。
     *
     * @param key   要插入或更新的键。
     * @param value 要插入或更新的值。
     * @return 如果键已存在，返回旧值；否则返回 null。
     * @throws IllegalArgumentException 如果 key 为 null，则抛出异常。
     */
    @Override
    public V put(K key, V value) {
        keyCheck(key); // 检查 key 是否为 null。

        Node<K, V> node = first;
        // 记录每一层的前驱节点。
        //noinspection rawtypes
        Node[] prevs = new Node[level];
        for (int i = level - 1; i >= 0; i--) {
            int cmp = -1;
            while (node.nexts[i] != null && (cmp = compare(key, node.nexts[i].key)) > 0) {
                node = node.nexts[i]; // 移动到下一个节点。
            }

            if (cmp == 0) { // 如果找到匹配的键，更新值并返回旧值。
                V oldV = node.nexts[i].value;
                node.nexts[i].value = value;
                return oldV;
            }
            prevs[i] = node; // 记录当前层的前驱节点。
        }

        int newLevel = randomLevel(); // 随机生成新节点的层数。
        Node<K, V> newNode = new Node<>(key, value, newLevel);

        for (int i = 0; i < newLevel; i++) {
            if (i >= level) { // 如果新节点的层数超过当前最大层数，直接连接到头节点。
                first.nexts[i] = newNode;
            } else {
                // 将新节点插入到对应层的链表中。
                //noinspection unchecked
                newNode.nexts[i] = prevs[i].nexts[i];
                prevs[i].nexts[i] = newNode;
            }
        }

        size++; // 更新跳表的大小。
        level = Math.max(level, newLevel); // 更新跳表的最大层数。

        return null;
    }

    /**
     * 从跳表中删除指定键的键值对。
     *
     * @param key 要删除的键。
     * @return 如果键存在，返回对应的值；否则返回 null。
     * @throws IllegalArgumentException 如果 key 为 null，则抛出异常。
     */
    @Override
    public V remove(K key) {
        keyCheck(key); // 检查 key 是否为 null。
        Node<K, V> node = first;
        // 记录每一层的前驱节点。
        //noinspection unchecked
        Node<K, V>[] prevs = new Node[level];
        boolean exist = false;
        for (int i = level - 1; i >= 0; i--) {
            int cmp = -1;
            while (node.nexts[i] != null && (cmp = compare(key, node.nexts[i].key)) > 0) {
                node = node.nexts[i]; // 移动到下一个节点。
            }
            if (cmp == 0) { // 如果找到匹配的键，标记为存在。
                exist = true;
            }
            prevs[i] = node; // 记录当前层的前驱节点。
        }

        if (!exist) { // 如果键不存在，返回 null。
            return null;
        }

        Node<K, V> removeNode = node.nexts[0]; // 获取要删除的节点。
        size--; // 更新跳表的大小。

        for (int i = 0; i < removeNode.nexts.length; i++) {
            prevs[i].nexts[i] = removeNode.nexts[i]; // 将前驱节点指向被删除节点的下一个节点。
        }

        int newLevel = level;
        while (--newLevel >= 0 && first.nexts[newLevel] == null) { // 调整跳表的最大层数。
            level = newLevel;
        }

        return removeNode.value; // 返回被删除节点的值。
    }

    /**
     * 随机生成新节点的层数。
     *
     * @return 新节点的层数。
     */
    private int randomLevel() {
        int level = 1;
        while (level < MAX_LEVEL && Math.random() < P) { // 根据概率决定是否提升层数。
            level++;
        }
        return level;
    }

    /**
     * 比较两个键的大小。
     *
     * @param k1 第一个键。
     * @param k2 第二个键。
     * @return 如果 k1 小于 k2，返回负数；如果相等，返回 0；如果大于，返回正数。
     */
    private int compare(K k1, K k2) {
        //noinspection unchecked
        return comparator != null ? comparator.compare(k1, k2) : ((Comparable<K>) k1).compareTo(k2);
    }

    /**
     * 检查键是否为 null。
     *
     * @param key 要检查的键。
     * @throws IllegalArgumentException 如果 key 为 null，则抛出异常。
     */
    private void keyCheck(K key) {
        if (key == null) {
            throw new IllegalArgumentException("key must not be null");
        }
    }

    /**
     * 表示跳表中节点的内部类。
     *
     * @param <K> 键的类型。
     * @param <V> 值的类型。
     */
    private static class Node<K, V> {
        K            key;   // 节点的键。
        V            value; // 节点的值。
        Node<K, V>[] nexts; // 指向下一节点的数组，表示不同层的链接。

        /**
         * 构造一个新的节点。
         *
         * @param key   节点的键。
         * @param value 节点的值。
         * @param level 节点的层数。
         */
        public Node(K key, V value, int level) {
            this.key = key;
            this.value = value;
            //noinspection unchecked
            this.nexts = new Node[level];
        }

        @Override
        public String toString() {
            return key + ":" + value + "_" + nexts.length; // 返回节点的字符串表示形式。
        }
    }
}
