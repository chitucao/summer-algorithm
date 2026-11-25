package top.chitucao.summerframework.algorithm;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

import java.util.Random;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.fenwicktree.DefaultFenwickTree;
import top.chitucao.summerframework.algorithm.fenwicktree.FenwickTree;

/**
 * FenwickTreeTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: FenwickTreeTests.java, v 0.1 2025-04-23 9:55 chitucao Exp $$
 */
public class FenwickTreeTests {

    @Test
    public void testFenwickTree() {
        int[] arr = { 1, -2, 3, 7, 2, 5, -4 }; // 前缀和 1 -1 2 9 11 16 12
        FenwickTree fenwickTree = new DefaultFenwickTree(arr);
        System.out.println(fenwickTree);

        assertEquals(2, fenwickTree.query(0, 2)); // 1 + -2 + 3
        assertEquals(12, fenwickTree.query(6)); // 全部元素之和
        assertEquals(10, fenwickTree.query(2, 3)); // 3 + 7

        fenwickTree.update(0, 2); // 2, -2, 3, 7, 2, 5, -4
        assertEquals(3, fenwickTree.query(0, 2));

        fenwickTree.add(1, 5); // 2, 3, 3, 7, 2, 5, -4
        assertEquals(8, fenwickTree.query(0, 2));

        // add 之后再 update，确认 nums 副本是同步的
        fenwickTree.update(1, 0); // 2, 0, 3, 7, 2, 5, -4
        assertEquals(5, fenwickTree.query(0, 2));

        // 不应修改调用方传入的数组
        assertArrayEquals(new int[] { 1, -2, 3, 7, 2, 5, -4 }, arr);
    }

    @Test
    public void testRandomAgainstBruteForce() {
        Random random = new Random(42);
        for (int round = 0; round < 50; round++) {
            int n = 1 + random.nextInt(64);
            int[] expected = new int[n];
            for (int i = 0; i < n; i++) {
                expected[i] = random.nextInt(201) - 100;
            }
            FenwickTree fenwickTree = new DefaultFenwickTree(expected);

            for (int op = 0; op < 200; op++) {
                int i = random.nextInt(n);
                int v = random.nextInt(201) - 100;
                switch (random.nextInt(3)) {
                    case 0:
                        fenwickTree.add(i, v);
                        expected[i] += v;
                        break;
                    case 1:
                        fenwickTree.update(i, v);
                        expected[i] = v;
                        break;
                    default:
                        int j = i + random.nextInt(n - i);
                        assertEquals(bruteSum(expected, i, j), fenwickTree.query(i, j));
                        assertEquals(bruteSum(expected, 0, j), fenwickTree.query(j));
                }
            }
        }
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void testIndexOutOfBounds() {
        new DefaultFenwickTree(new int[] { 1, 2, 3 }).add(3, 1);
    }

    private static int bruteSum(int[] arr, int left, int right) {
        int sum = 0;
        for (int k = left; k <= right; k++) {
            sum += arr[k];
        }
        return sum;
    }

}
