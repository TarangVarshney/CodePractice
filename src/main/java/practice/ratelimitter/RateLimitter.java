package practice.ratelimitter;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class RateLimitter {
    private final long capacity;
    private double availableTokens;
    private final long ratePerSecond;
    private long lastFilledTime;

    RateLimitter(long capacity, long ratePerSecond){
        this.capacity = capacity;
        this.ratePerSecond = ratePerSecond;
        this.availableTokens = capacity;
        this.lastFilledTime = System.nanoTime();
    }

    ReentrantLock lock = new ReentrantLock();

    public boolean acquireLock(long timeout, TimeUnit unit) throws InterruptedException {
        long maxWaitDuration = System.nanoTime()+unit.toNanos(timeout);
         while(System.nanoTime() < maxWaitDuration){
             lock.lock();
             try{
                refillTokens();
                if(availableTokens >= 1){
                    availableTokens--;
                    return true;
                }
             }
             finally {
                 lock.unlock();
             }
             Thread.sleep(5);
         }
            return false;
    }

    private void refillTokens() {
        double tokensToAdd = (System.nanoTime() - lastFilledTime)/1000000000.0 * ratePerSecond;
        if(tokensToAdd > 0){
            availableTokens = Math.min(capacity, availableTokens+tokensToAdd);
            lastFilledTime = System.nanoTime();
        }
    }
}
