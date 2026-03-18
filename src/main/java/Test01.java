public class Test01 {


    public static void main(String[] args) {

        Test printer = new Test();

        Thread evenThread = new Thread(() -> {
            try {
                printer.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        Thread oddThread = new Thread(() -> {
            try {
                printer.printOdd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        evenThread.start();
        oddThread.start();
    }

    static class Test{
        int num = 1;
        int MAX = 50;

        public synchronized void printOdd() throws InterruptedException {
            while(num<=MAX){
                if(num %2 == 0){
                    wait();
                } else {
                    System.out.print(Thread.currentThread().getName()+" : "+num);
                    num++;
                    notify();
                }
            }

        }

        public synchronized void printEven() throws InterruptedException {
            while(num<=MAX){
                if(num%2 !=0){
                    wait();
                } else {
                    System.out.print(Thread.currentThread().getName()+" : "+num);
                    num++;
                    notify();
                }
            }
        }
    }


}
