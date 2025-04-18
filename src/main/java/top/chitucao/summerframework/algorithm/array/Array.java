package top.chitucao.summerframework.algorithm.array;

/**
 * Array 接口定义了一组操作方法，用于实现动态数组的基本功能。
 * 动态数组是一种支持动态调整大小的数据结构，提供了灵活的元素增删查改功能。
 *
 * @param <E> 数组中存储的元素类型，支持泛型以适应不同类型的元素。
 * @author chitucao(zhonggang.zhu)
 * @version Id: Array.java, v 0.1 2025-04-18 13:49 chitucao Exp $$
 */
public interface Array<E> {

    /**
     * 获取数组中元素的数量。
     *
     * @return 数组中元素的数量。
     */
    int getSize();

    /**
     * 判断数组是否为空。
     *
     * @return 如果数组为空返回 true，否则返回 false。
     */
    boolean isEmpty();

    /**
     * 在指定索引位置插入一个元素。如果索引超出范围，则行为未定义。
     *
     * @param index 插入位置的索引。
     * @param element 要插入的元素。
     */
    void add(int index, E element);

    /**
     * 在数组末尾添加一个元素。
     *
     * @param element 要添加的元素。
     */
    void addLast(E element);

    /**
     * 在数组开头添加一个元素。
     *
     * @param element 要添加的元素。
     */
    void addFirst(E element);

    /**
     * 获取指定索引位置的元素。如果索引超出范围，则行为未定义。
     *
     * @param index 要获取元素的索引。
     * @return 指定索引位置的元素。
     */
    E get(int index);

    /**
     * 获取数组的第一个元素。如果数组为空，则行为未定义。
     *
     * @return 数组的第一个元素。
     */
    E getFirst();

    /**
     * 获取数组的最后一个元素。如果数组为空，则行为未定义。
     *
     * @return 数组的最后一个元素。
     */
    E getLast();

    /**
     * 修改指定索引位置的元素值。如果索引超出范围，则行为未定义。
     *
     * @param index 要修改元素的索引。
     * @param element 新的元素值。
     */
    void set(int index, E element);

    /**
     * 判断数组是否包含指定的元素。
     *
     * @param element 要查找的元素。
     * @return 如果数组包含该元素返回 true，否则返回 false。
     */
    boolean contains(E element);

    /**
     * 查找指定元素在数组中的索引。如果未找到该元素，则返回 -1。
     *
     * @param element 要查找的元素。
     * @return 元素的索引，或 -1 表示未找到。
     */
    int find(E element);

    /**
     * 清空数组中的所有元素。
     */
    void clear();

    /**
     * 移除指定索引位置的元素，并返回被移除的元素。如果索引超出范围，则行为未定义。
     *
     * @param index 要移除元素的索引。
     * @return 被移除的元素。
     */
    E remove(int index);

    /**
     * 移除并返回数组的第一个元素。如果数组为空，则行为未定义。
     *
     * @return 被移除的第一个元素。
     */
    E removeFirst();

    /**
     * 移除并返回数组的最后一个元素。如果数组为空，则行为未定义。
     *
     * @return 被移除的最后一个元素。
     */
    E removeLast();

    /**
     * 移除数组中第一个匹配的指定元素。如果数组不包含该元素，则无操作。
     *
     * @param element 要移除的元素。
     */
    void remove(E element);

    /**
     * 交换数组中两个指定索引位置的元素。如果任意索引超出范围，则行为未定义。
     *
     * @param i 第一个元素的索引。
     * @param j 第二个元素的索引。
     */
    void swap(int i, int j);
}
