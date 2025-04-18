package top.chitucao.summerframework.algorithm.array;

import java.util.Collection;
import java.util.Objects;

/**
 * 动态数组（DynamicArray）类实现了 Array 接口，提供了一种支持动态调整大小的数组实现。
 * 动态数组在需要时会自动扩容或缩容，以适应元素数量的变化。
 *
 * @param <E> 数组中存储的元素类型，支持泛型以适应不同类型的元素。
 * @author chitucao(zhonggang.zhu)
 * @version Id: DynamicArray.java, v 0.1 2025-04-18 13:53 chitucao Exp $$
 */
public class DynamicArray<E> implements Array<E> {

    private E[] data; // 存储数组元素的底层数据结构
    private int size; // 当前数组中实际存储的元素数量

    /**
     * 构造一个默认容量为 10 的动态数组。
     */
    public DynamicArray() {
        this(10);
    }

    public DynamicArray(Collection<E> elements) {
        //noinspection unchecked
        data = (E[]) new Object[elements.size()];
        int index = 0;
        for (E element : elements) {
            data[index++] = element;
        }
        size = elements.size();
    }

    /**
     * 构造一个指定初始容量的动态数组。
     *
     * @param capacity 初始容量。
     */
    public DynamicArray(int capacity) {
        //noinspection unchecked
        data = (E[]) new Object[capacity];
        size = 0;
    }

    /**
     * 构造一个基于已有数组内容的动态数组。
     *
     * @param arr 已有数组。
     */
    public DynamicArray(E[] arr) {
        //noinspection unchecked
        data = (E[]) new Object[arr.length];
        System.arraycopy(arr, 0, data, 0, arr.length);
        size = arr.length;
    }

    /**
     * 获取数组中元素的数量。
     *
     * @return 数组中元素的数量。
     */
    @Override
    public int getSize() {
        return size;
    }

    /**
     * 判断数组是否为空。
     *
     * @return 如果数组为空返回 true，否则返回 false。
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 在指定索引位置插入一个元素。如果数组已满，则会自动扩容。
     *
     * @param index 插入位置的索引。
     * @param element 要插入的元素。
     */
    @Override
    public void add(int index, E element) {
        addRangeCheck(index); // 检查索引范围是否合法
        if (size == data.length) {
            resize(2 * data.length); // 扩容为原容量的两倍
        }
        for (int i = size - 1; i >= index; i--) {
            data[i + 1] = data[i]; // 将索引及之后的元素向后移动一位
        }
        data[index] = element; // 插入新元素
        size++; // 更新数组大小
    }

    /**
     * 在数组末尾添加一个元素。
     *
     * @param element 要添加的元素。
     */
    @Override
    public void addLast(E element) {
        add(size, element); // 等价于在最后位置插入元素
    }

    /**
     * 在数组开头添加一个元素。
     *
     * @param element 要添加的元素。
     */
    @Override
    public void addFirst(E element) {
        add(0, element); // 等价于在第一个位置插入元素
    }

    /**
     * 获取指定索引位置的元素。
     *
     * @param index 要获取元素的索引。
     * @return 指定索引位置的元素。
     */
    @Override
    public E get(int index) {
        rangeCheck(index); // 检查索引范围是否合法
        return data[index];
    }

    /**
     * 获取数组的第一个元素。
     *
     * @return 数组的第一个元素。
     */
    @Override
    public E getFirst() {
        return get(0); // 等价于获取索引为 0 的元素
    }

    /**
     * 获取数组的最后一个元素。
     *
     * @return 数组的最后一个元素。
     */
    @Override
    public E getLast() {
        return get(size - 1); // 等价于获取最后一个索引位置的元素
    }

    /**
     * 修改指定索引位置的元素值。
     *
     * @param index 要修改元素的索引。
     * @param element 新的元素值。
     */
    @Override
    public void set(int index, E element) {
        rangeCheck(index); // 检查索引范围是否合法
        data[index] = element; // 修改元素值
    }

    /**
     * 判断数组是否包含指定的元素。
     *
     * @param element 要查找的元素。
     * @return 如果数组包含该元素返回 true，否则返回 false。
     */
    @Override
    public boolean contains(E element) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], element)) {
                return true; // 找到匹配的元素
            }
        }
        return false; // 遍历结束未找到匹配的元素
    }

    /**
     * 查找指定元素在数组中的索引。如果未找到该元素，则返回 -1。
     *
     * @param element 要查找的元素。
     * @return 元素的索引，或 -1 表示未找到。
     */
    @Override
    public int find(E element) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(data[i], element)) {
                return i; // 找到匹配的元素并返回索引
            }
        }
        return -1; // 遍历结束未找到匹配的元素
    }

    /**
     * 清空数组中的所有元素。
     */
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null; // 将每个元素置为 null
        }
        size = 0; // 重置数组大小
    }

    /**
     * 移除指定索引位置的元素，并返回被移除的元素。
     *
     * @param index 要移除元素的索引。
     * @return 被移除的元素。
     */
    @Override
    public E remove(int index) {
        rangeCheck(index); // 检查索引范围是否合法
        E ret = data[index]; // 保存被移除的元素
        for (int i = index + 1; i < size; i++) {
            data[i - 1] = data[i]; // 将索引之后的元素向前移动一位
        }
        size--; // 更新数组大小
        data[size] = null; // 将最后一个位置置为 null
        if (size == data.length / 4 && data.length / 2 != 0) {
            resize(data.length / 2); // 缩容为原容量的一半（避免复杂度震荡）
        }
        return ret; // 返回被移除的元素
    }

    /**
     * 移除并返回数组的第一个元素。
     *
     * @return 被移除的第一个元素。
     */
    @Override
    public E removeFirst() {
        return remove(0); // 等价于移除索引为 0 的元素
    }

    /**
     * 移除并返回数组的最后一个元素。
     *
     * @return 被移除的最后一个元素。
     */
    @Override
    public E removeLast() {
        return remove(size - 1); // 等价于移除最后一个索引位置的元素
    }

    /**
     * 移除数组中第一个匹配的指定元素。
     *
     * @param element 要移除的元素。
     */
    @Override
    public void remove(E element) {
        int index = find(element); // 查找元素的索引
        if (index != -1) {
            remove(index); // 如果找到则移除该索引位置的元素
        }
    }

    /**
     * 交换数组中两个指定索引位置的元素。
     *
     * @param i 第一个元素的索引。
     * @param j 第二个元素的索引。
     */
    @Override
    public void swap(int i, int j) {
        rangeCheck(i); // 检查第一个索引是否合法
        rangeCheck(j); // 检查第二个索引是否合法
        if (i == j) {
            return; // 如果索引相同则无需交换
        }
        E temp = data[i]; // 临时保存第一个元素
        data[i] = data[j]; // 交换两个元素
        data[j] = temp;
    }

    /**
     * 返回动态数组的字符串表示形式。
     *
     * @return 动态数组的字符串表示形式。
     */
    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        res.append(String.format("DynamicArray: size = %d , capacity = %d \n", size, data.length));
        res.append('[');
        for (int i = 0; i < size; i++) {
            res.append(data[i]);
            if (i != size - 1) {
                res.append(", ");
            }
        }
        res.append(']');
        return res.toString();
    }

    /**
     * 调整数组的容量。
     *
     * @param newCapacity 新的容量。
     */
    private void resize(int newCapacity) {
        //noinspection unchecked
        E[] newData = (E[]) new Object[newCapacity];
        System.arraycopy(data, 0, newData, 0, size); // 将原数组内容复制到新数组
        data = newData; // 更新底层数据结构
    }

    /**
     * 检查索引是否超出范围。如果超出范围则抛出异常。
     *
     * @param index 要检查的索引。
     */
    private void rangeCheck(int index) {
        if (index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("index must >= 0 and < size");
        }
    }

    /**
     * 检查插入索引是否超出范围。如果超出范围则抛出异常。
     *
     * @param index 要检查的插入索引。
     */
    private void addRangeCheck(int index) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException("add index must >= 0 and <= size");
        }
    }
}
