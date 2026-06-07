public class CounterConcurrency {

    
    private volatile boolean upDone = false;

    public static void main(String[] args) {
        CounterConcurrency demo = new CounterConcurrency();
        demo.runCounters();
    }

    public void runCounters() {
        Thread countUpThread = new Thread(new CountUpTask(), "CountUpThread");
        Thread countDownThread = new Thread(new CountDownTask(), "CountDownThread");

        // Start the first thread
        countUpThread.start();

        
        try {
            countUpThread.join(); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        
        upDone = true;

        
        countDownThread.start();

        
        try {
            countDownThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Both counters completed.");
    }

    
    private static class CountUpTask implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i <= 20; i++) {
                System.out.println(Thread.currentThread().getName() + " : " + i);
                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    
    private static class CountDownTask implements Runnable {
        @Override
        public void run() {
            for (int i = 20; i >= 0; i--) {
                System.out.println(Thread.currentThread().getName() + " : " + i);
                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }
}
