package top.chitucao.summerframework.algorithm.graph;

/**
 * WeightManager
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: WeightManager.java, v 0.1 2025-04-18 16:32 chitucao Exp $$
 */
public interface WeightManager<E> {
    int compare(E w1, E w2);

    E add(E w1, E w2);

    E zero();
}