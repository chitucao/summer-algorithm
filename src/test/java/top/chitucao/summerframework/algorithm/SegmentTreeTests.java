package top.chitucao.summerframework.algorithm;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.segmenttree.DefaultSegmentTree;
import top.chitucao.summerframework.algorithm.segmenttree.SegmentTree;

/**
 * SegmentTreeTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: SegmentTreeTests.java, v 0.1 2025-04-23 18:14 chitucao Exp $$
 */
public class SegmentTreeTests {

    @Test
    public void testCreate() {
        Integer[] nums = { -2, 0, 3, -5, 2, -1 };
        SegmentTree<Integer> segTree = new DefaultSegmentTree<>(nums, Integer::sum);
        // [-3, 1, -4, -2, 3, -3, -1, -2, 0, null, null, -5, 2, null, null, null, null, null, null, null, null, null, null, null]
        System.out.println(segTree);
    }

    @Test
    public void testQuery() {
        Integer[] nums = { -2, 0, 3, -5, 2, -1 };
        SegmentTree<Integer> segTree = new DefaultSegmentTree<>(nums, Integer::sum);
        System.out.println(segTree);

        // 1
        System.out.println(segTree.query(0, 2));
        // -1
        System.out.println(segTree.query(2, 5));
        // -3
        System.out.println(segTree.query(0, 5));
    }

    @Test
    public void testSet() {
        Integer[] nums = { -2, 0, 3, -5, 2, -1 };
        SegmentTree<Integer> segTree = new DefaultSegmentTree<>(nums, Integer::sum);
        // [-3,   1, -4,   -2, 3, -3, -1,   -2, 0, null, null, -5, 2, null, null,   null, null, null, null, null, null, null, null, null]
        System.out.println(segTree);

        segTree.set(1, 2);
        // [-1, 3, -4, 0, 3, -3, -1, -2, 2, null, null, -5, 2, null, null, null, null, null, null, null, null, null, null, null]
        System.out.println(segTree);
    }

    @Test
    public void testMax() {
        Integer[] nums = { -2, 0, 3, -5, 2, -1 };

        // 最大值
        SegmentTree<Integer> segTree = new DefaultSegmentTree<>(nums, Math::max);
        System.out.println(segTree);

        Integer max = segTree.query(0, 2);
        System.out.println(max);
    }

    @Test
    public void testMin() {
        Integer[] nums = { -2, 0, 3, -5, 2, -1 };

        // 最大值
        SegmentTree<Integer> segTree = new DefaultSegmentTree<>(nums, Math::min);
        System.out.println(segTree);

        Integer min = segTree.query(0, 2);
        System.out.println(min);
    }
}