package practice.ratelimitter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        RateLimitter limitter = new RateLimitter(10, 2);
        ExecutorService exe = Executors.newFixedThreadPool(100);
        for(int i = 0;i<20;i++){
            int requestId = i;
            exe.submit(()->{
                try {
                    if (limitter.acquireLock(2, TimeUnit.SECONDS)){
                        System.out.println("Request succed "+requestId);
                    }else {
                        System.out.println("Request denied "+requestId);
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
        }
    }
}
