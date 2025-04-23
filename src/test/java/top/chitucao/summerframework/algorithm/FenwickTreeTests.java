package top.chitucao.summerframework.algorithm;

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
        int[] arr = { 1, -2, 3, 7, 2, 5, -4 }; //sum 1 -1 2 9 11 16 12
        //tree      0 1, -1, 3, 9, 2, 7, -4
        FenwickTree fenwickTree = new DefaultFenwickTree(arr);
        System.out.println(fenwickTree);

        int sum = fenwickTree.query(0, 2); // 3+ -1 = 2
        System.out.println(sum);

        // data   2, -2, 3,  7, 2, 5, -4    // sum 2 0 3 10 12 17 13
        // tree 0 2,  0, 3, 10, 2, 7, -4
        fenwickTree.update(0, 2); // 3 + 0 = 3
        int sum2 = fenwickTree.query(0, 2);
        System.out.println(sum2);
    }

}