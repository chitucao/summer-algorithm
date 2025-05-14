package top.chitucao.summerframework.algorithm.others.thread;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * OddEvenThread
 *
 * @author chitucao(zhonggang.zhu)
 * @version Id: OddEvenThread.java, v 0.1 2025-04-27 15:33 chitucao Exp $$
 */
public class OddEvenThread {

    static Object        lock = new Object();
    static AtomicInteger num  = new AtomicInteger(1);

    public static void main(String[] args) {
        Runnable r1 = () -> {
            synchronized (lock) {
                try {

                    if (num.get() <= 4) {
                        System.out.println(Thread.currentThread().getName() + "打印：" + num);
                        num.getAndIncrement();
                    }
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    lock.notify();
                }
            }
        };

        Runnable r2 = () -> {
            synchronized (lock) {
                try {
                    if (num.get() <= 4) {
                        System.out.println(Thread.currentThread().getName() + "打印：" + num);
                        num.getAndIncrement();
                    }
                    lock.wait();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } finally {
                    lock.notify();
                }
            }
        };

        while (true) {
            new Thread(r1, "奇数线程").start();
            new Thread(r2, "偶数线程").start();
        }
    }

}