package top.chitucao.summerframework.algorithm.segmenttree;

/**
 * Merger
 * @author chitucao(zhonggang.zhu)
 * @version Id: Merger.java, v 0.1 2025-04-23 17:57 chitucao Exp $$
 */
public interface Merger<E> {
    E merge(E a, E b);
}