package top.chitucao.summerframework.algorithm;

import org.junit.Test;

import top.chitucao.summerframework.algorithm.unionfind.GenericUnionFind;

/**
 * UnionFindTests
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: UnionFindTests.java, v 0.1 2025-04-18 17:45 chitucao Exp $$
 */
public class UnionFindTests {

    @Test
    public void testMapUnionFind() {
        Integer[] arr = { 1, 2, 3, 9 };
        GenericUnionFind<Integer> uf = new GenericUnionFind<>(arr);

        uf.union(1, 2);
        uf.union(2, 3);
        uf.union(2, 9);
        System.out.println(uf.connected(1, 3));
        System.out.println(uf.connected(1, 4));
        System.out.println(uf.connected(1, 9));
    }

}