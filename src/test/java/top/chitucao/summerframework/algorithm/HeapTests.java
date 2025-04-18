package top.chitucao.summerframework.algorithm;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.heap.MaxHeap;
import top.chitucao.summerframework.algorithm.heap.MinHeap;

/**
 * HeapTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: HeapTests.java, v 0.1 2025-04-18 14:54 chitucao Exp $$
 */
public class HeapTests {
    @Test
    public void testMaxHeap() {
        //                        62
        //                      /    \
        //                    41      30
        //                   /  \    /  \
        //                 28   19  22  13
        //                / \   /
        //              16  17 15
        int[] arr = { 62, 41, 30, 28, 16, 22, 13, 19, 17, 15 };

        MaxHeap<Integer> maxHeap = new MaxHeap<>();
        for (int i : arr) {
            maxHeap.add(i);
        }
        // 62, 41, 30, 28, 16, 22, 13, 19, 17, 15
        System.out.println(maxHeap);

        // 62, 52, 30, 28, 41, 22, 13, 19, 17, 15, 16
        maxHeap.add(52);
        System.out.println(maxHeap);

        // 52, 41, 30, 28, 16, 22, 13, 19, 17, 15
        maxHeap.remove();
        System.out.println(maxHeap);

        // 30, 28, 41, 22, 16, 15, 13, 19, 17
        maxHeap.remove();
        System.out.println(maxHeap);
    }

    @Test
    public void testMinHeap() {
        int[] arr = { 10, 20, 15, 25, 50, 30, 40, 35, 45 };

        MinHeap<Integer> minHeap = new MinHeap<>();
        for (int i : arr) {
            minHeap.add(i);
        }
        // [10, 20, 15, 25, 50, 30, 40, 35, 45]
        System.out.println(minHeap);

        // 10,16,15,25,20,30,40,35,45,50
        minHeap.add(16);
        System.out.println(minHeap);

        // 15, 16, 30, 25, 20, 50, 40, 35, 45
        minHeap.remove();
        System.out.println(minHeap);

        // 16, 20, 30, 25, 45, 50, 40, 35
        minHeap.remove();
        System.out.println(minHeap);
    }

}