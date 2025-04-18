package top.chitucao.summerframework.algorithm.heap;

import java.util.Collection;

/**
 * 堆（Heap）接口定义了一组操作方法，用于实现堆数据结构的基本功能。
 * 堆是一种特殊的完全二叉树结构，通常用于实现优先队列等场景。
 *
 * @param <E> 堆中存储的元素类型，支持泛型以适应不同类型的元素。
 */
public interface Heap<E> {

    /**
     * 获取堆中元素的数量。
     *
     * @return 堆中元素的数量。
     */
    int size();

    /**
     * 判断堆是否为空。
     *
     * @return 如果堆为空返回 true，否则返回 false。
     */
    boolean isEmpty();

    /**
    * 向堆中添加一个元素。
    *
    * @param element 要添加的元素。
    */
    void add(E element);

    /**
     * 将集合中的所有元素添加到堆中。
     *
     * @param elements 要添加的元素集合。
     */
    void addAll(Collection<E> elements);

    /**
     * 将数组中的所有元素添加到堆中。
     *
     * @param elements 要添加的元素数组。
     */
    void addAll(E[] elements);

    /**
     * 清空堆中的所有元素。
     */
    void clear();

    /**
     * 获取堆顶元素（通常是最大或最小值，取决于堆的类型）。
     *
     * @return 堆顶元素。如果堆为空，则行为未定义。
     */
    E get();

    /**
     * 移除并返回堆顶元素。
     *
     * @return 被移除的堆顶元素。如果堆为空，则行为未定义。
     */
    E remove();

    /**
     * 替换堆顶元素，并返回被替换的旧堆顶元素。
     *
     * @param element 用于替换堆顶的新元素。
     * @return 被替换的旧堆顶元素。
     */
    E replace(E element);
}
