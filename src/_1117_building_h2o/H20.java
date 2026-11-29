package _1117_building_h2o;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

class H2O {
    private final Semaphore hydrogenSemaphore = new Semaphore(2);
    private final Semaphore oxygenSemaphore = new Semaphore(1);
    private final CyclicBarrier barrier;

    public H2O() {
        barrier = new CyclicBarrier(3, () -> {
            hydrogenSemaphore.release(2);
            oxygenSemaphore.release(1);
        });
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogenSemaphore.acquire();
        releaseHydrogen.run();

        try {
            barrier.await();
        } catch (BrokenBarrierException _) {
            Thread.currentThread().interrupt();
        }
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygenSemaphore.acquire();
        releaseOxygen.run();

        try {
            barrier.await();
        } catch (BrokenBarrierException _) {
            Thread.currentThread().interrupt();
        }
    }
}
