package _1114_print_in_order;

import java.util.concurrent.Semaphore;

class Foo {

    private final Semaphore secondExecution = new Semaphore(0);
    private final Semaphore thirdExecution = new Semaphore(0);

    public Foo() {

    }

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        secondExecution.release();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        secondExecution.acquire();
        printSecond.run();
        thirdExecution.release();
    }

    public void third(Runnable printThird) throws InterruptedException {
        thirdExecution.acquire();
        printThird.run();
    }
}
