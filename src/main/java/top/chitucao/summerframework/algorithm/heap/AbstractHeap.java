package top.chitucao.summerframework.algorithm.heap;

import java.util.Collection;
import java.util.Comparator;

import top.chitucao.summerframework.algorithm.utils.ArrayUtils;
import top.chitucao.summerframework.algorithm.utils.CollectionUtils;

/**
 * AbstractHeap
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: AbstractHeap.java, v 0.1 2025-04-18 11:00 chitucao Exp $$
 */
public abstract class AbstractHeap<E> implements Heap<E> {

    protected E[]              data;
    protected int              size;
    protected Comparator<E>    comparator;

    protected static final int DEFAULT_CAPACITY = 10;

    public AbstractHeap() {
        //noinspection unchecked
        this.data = (E[]) new Object[DEFAULT_CAPACITY];
    }

    public AbstractHeap(Comparator<E> comparator) {
        this.comparator = comparator;
        //noinspection unchecked
        this.data = (E[]) new Object[DEFAULT_CAPACITY];
    }

    public AbstractHeap(Collection<E> data) {
        this(data, null);
    }

    public AbstractHeap(E[] data) {
        this(data, null);
    }

    public AbstractHeap(E[] data, Comparator<E> comparator) {
        this.comparator = comparator;
        size = data == null ? 0 : data.length;

        if (size == 0) {
            //noinspection unchecked
            this.data = (E[]) new Object[DEFAULT_CAPACITY];
        } else {
            int capacity = Math.max(size, DEFAULT_CAPACITY);
            //noinspection unchecked
            this.data = (E[]) new Object[capacity];
            int i = 0;
            for (E element : data) {
                this.data[i++] = element;
            }
            heapify();
        }
    }

    public AbstractHeap(Collection<E> data, Comparator<E> comparator) {
        this.comparator = comparator;
        size = data == null ? 0 : data.size();

        if (size == 0) {
            //noinspection unchecked
            this.data = (E[]) new Object[DEFAULT_CAPACITY];
        } else {
            int capacity = Math.max(size, DEFAULT_CAPACITY);
            //noinspection unchecked
            this.data = (E[]) new Object[capacity];
            int i = 0;
            for (E element : data) {
                this.data[i++] = element;
            }
            heapify();
        }
    }

    /**
     * 获取堆中元素的数量。
     *
     * @return 堆中元素的数量。
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * 判断堆是否为空。
     *
     * @return 如果堆为空返回 true，否则返回 false。
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 将集合中的所有元素添加到堆中。
     *
     * @param data 要添加的元素集合。
     */
    @Override
    public void addAll(Collection<E> data) {
        if (CollectionUtils.isEmpty(data)) {
            return;
        }
        for (E element : data) {
            add(element);
        }
    }

    /**
     * 将数组中的所有元素添加到堆中。
     *
     * @param data 要添加的元素数组。
     */
    @Override
    public void addAll(E[] data) {
        if (ArrayUtils.isEmpty(data)) {
            return;
        }
        for (E element : data) {
            add(element);
        }
    }

    /**
    * 向堆中添加一个元素。
    *
    * @param element 要添加的元素。
    */
    @Override
    public void add(E element) {
        elementNotNullCheck(element);
        ensureCapacity(size + 1);
        data[size++] = element;
        siftUp(size - 1);
    }

    /**
     * 清空堆中的所有元素。
     */
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    /**
     * 获取堆顶元素（通常是最大或最小值，取决于堆的类型）。
     *
     * @return 堆顶元素。如果堆为空，则行为未定义。
     */
    @Override
    public E get() {
        emptyCheck();
        return data[0];
    }

    /**
     * 移除并返回堆顶元素。
     *
     * @return 被移除的堆顶元素。如果堆为空，则行为未定义。
     */
    @Override
    public E remove() {
        emptyCheck();

        E root = data[0];
        int lastIndex = --size;
        data[0] = data[lastIndex];
        data[lastIndex] = null;

        siftDown(0);
        return root;
    }

    /**
     * 替换堆顶元素，并返回被替换的旧堆顶元素。
     *
     * @param element 用于替换堆顶的新元素。
     * @return 被替换的旧堆顶元素。
     */
    @Override
    public E replace(E element) {
        elementNotNullCheck(element);

        E root = null;
        if (size == 0) {
            data[0] = element;
            size++;
        } else {
            root = data[0];
            data[0] = element;
            siftDown(0);
        }
        return root;
    }

    @Override
    public String toString() {
        StringBuilder res = new StringBuilder();
        res.append(String.format("Heap: size = %d , capacity = %d \n", size, data.length));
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

    protected void heapify() {
        // 自下而上的下滤
        for (int i = (size >> 1) - 1; i >= 0; i--) {
            siftDown(i);
        }
    }

    protected abstract void siftDown(int index);

    protected abstract void siftUp(int index);

    protected void swap(int k, int j) {
        E temp = data[k];
        data[k] = data[j];
        data[j] = temp;
    }

    protected int parent(int index) {
        return (index - 1) >> 1;
    }

    protected int leftChild(int index) {
        return index >> 1 + 1;
    }

    protected int rightChild(int index) {
        return index * 2 + 2;
    }

    private void ensureCapacity(int capacity) {
        int oldCapacity = data.length;
        if (oldCapacity >= capacity) {
            return;
        }
        // 新容量为旧容量的1.5倍
        int newCapacity = oldCapacity + (oldCapacity >> 1);
        //noinspection unchecked
        E[] newdata = (E[]) new Object[newCapacity];
        System.arraycopy(data, 0, newdata, 0, size);
        data = newdata;
    }

    protected int compare(E e1, E e2) {
        //noinspection unchecked
        return comparator != null ? comparator.compare(e1, e2) : ((Comparable<E>) e1).compareTo(e2);
    }

    private void emptyCheck() {
        if (size == 0) {
            throw new IndexOutOfBoundsException("Heap is empty");
        }
    }

    protected void elementNotNullCheck(E element) {
        if (element == null) {
            throw new IllegalArgumentException("element must not be null");
        }
    }
}