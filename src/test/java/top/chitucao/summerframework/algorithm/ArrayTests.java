package top.chitucao.summerframework.algorithm;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.array.Array;
import top.chitucao.summerframework.algorithm.array.DynamicArray;

/**
 * ArrayTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: ArrayTests.java, v 0.1 2025-04-18 14:39 chitucao Exp $$
 */
public class ArrayTests {

    @Test
    public void testToString() {
        Array<Integer> dynamicArray = new DynamicArray<>();
        for (int i = 0; i < 10; i++) {
            dynamicArray.addLast(i);
        }

        dynamicArray.removeLast();
        dynamicArray.removeFirst();

        System.out.println(dynamicArray);
    }

}