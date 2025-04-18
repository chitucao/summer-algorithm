package top.chitucao.summerframework.algorithm.heap;

/**
 * Heaps
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: Heaps.java, v 0.1 2025-04-18 10:55 chitucao Exp $$
 */
public class Heaps {

    public static <E> Heap<E> newMinHeap() {
        return new MinHeap<E>();
    }

    public static <E> Heap<E> newMaxHeap() {
        return new MaxHeap<>();
    }

}