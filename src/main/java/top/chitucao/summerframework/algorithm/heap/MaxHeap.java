package top.chitucao.summerframework.algorithm.heap;

import java.util.Collection;
import java.util.Comparator;

/**
 * MaxHeap
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: MaxHeap.java, v 0.1 2025-04-18 11:30 chitucao Exp $$
 */
public class MaxHeap<E> extends AbstractHeap<E> {

    public MaxHeap() {
        super();
    }

    public MaxHeap(Comparator<E> comparator) {
        super(comparator);
    }

    public MaxHeap(E[] elements) {
        super(elements);
    }

    public MaxHeap(Collection<E> elements) {
        super(elements);
    }

    public MaxHeap(E[] elements, Comparator<E> comparator) {
        super(elements, comparator);
    }

    public MaxHeap(Collection<E> elements, Comparator<E> comparator) {
        super(elements, comparator);
    }

    @Override
    protected void siftDown(int index) {
        int j = leftChild(index);
        while (j < size) {
            if (j + 1 < size && compare(data[j + 1], data[j]) > 0) {
                j++;
            }
            if (compare(data[index], data[j]) >= 0) {
                break;
            }
            swap(j, index);
            index = j;
        }
    }

    @Override
    protected void siftUp(int index) {
        while (index > 0 && compare(data[index], data[parent(index)]) > 0) {
            swap(index, parent(index));
            index = parent(index);
        }
    }
}