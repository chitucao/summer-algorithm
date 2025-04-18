package top.chitucao.summerframework.algorithm.heap;

import java.util.Collection;
import java.util.Comparator;

/**
 * MinHeap
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: MinHeap.java, v 0.1 2025-04-18 10:54 chitucao Exp $$
 */
public class MinHeap<E> extends AbstractHeap<E> {

    public MinHeap() {
        super();
    }

    public MinHeap(Comparator<E> comparator) {
        super(comparator);
    }

    public MinHeap(E[] elements) {
        super(elements);
    }

    public MinHeap(Collection<E> elements) {
        super(elements);
    }

    public MinHeap(E[] elements, Comparator<E> comparator) {
        super(elements, comparator);
    }

    public MinHeap(Collection<E> elements, Comparator<E> comparator) {
        super(elements, comparator);
    }

    @Override
    protected void siftDown(int index) {
        int j = leftChild(index);
        while (j < size) {
            // 本质上是选取root、left、right中的最小值作为root，所以这里选选取子节点的最小值索引
            if (j + 1 < size && compare(data[j + 1], data[j]) < 0) {
                j++;
            }
            // 如果当前元素已经是最小的节点了，就没没必要继续向下走了
            if (compare(data[index], data[j]) <= 0) {
                break;
            }
            // 交换父节点和子节点的值，并且设置新的父节点索引为子节点的索引
            swap(j, index);
            index = j;
        }
    }

    @Override
    protected void siftUp(int index) {
        while (index > 0 && compare(data[index], data[parent(index)]) < 0) {
            swap(index, parent(index));
            index = parent(index);
        }
    }
}