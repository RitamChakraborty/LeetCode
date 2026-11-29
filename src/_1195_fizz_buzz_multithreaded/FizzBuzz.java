package _1195_fizz_buzz_multithreaded;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntConsumer;

class FizzBuzz {
    private final Semaphore fizzSemaphore = new Semaphore(0);
    private final Semaphore buzzSemaphore = new Semaphore(0);
    private final Semaphore fizzBuzzSemaphore = new Semaphore(0);
    private final Semaphore numberSemaphore = new Semaphore(0);
    private final AtomicInteger index = new AtomicInteger(1);

    public FizzBuzz(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                fizzBuzzSemaphore.release();
            } else if (i % 5 == 0) {
                buzzSemaphore.release();
            } else if (i % 3 == 0) {
                fizzBuzzSemaphore.release();
            } else {
                numberSemaphore.release();
            }
        }
    }

    // printFizz.run() outputs "fizz".
    public void fizz(Runnable printFizz) throws InterruptedException {
        fizzSemaphore.acquire();
        printFizz.run();
    }

    // printBuzz.run() outputs "buzz".
    public void buzz(Runnable printBuzz) throws InterruptedException {
        buzzSemaphore.acquire();
        printBuzz.run();
    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        fizzBuzzSemaphore.acquire();
        printFizzBuzz.run();
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void number(IntConsumer printNumber) throws InterruptedException {
        numberSemaphore.acquire();
        printNumber.accept(index.get());
    }
}