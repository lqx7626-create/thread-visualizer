public class Writer implements Runnable{
    private final Counter counter;
    private final ExperimentListener listener;


        Writer(Counter counter,ExperimentListener listener) {
            this.counter = counter;
            this.listener = listener;
        }

        @Override
        public void run() {
            for (int i = 0; i < 20; i++) {
                int value = counter.increment();
                listener.onWrite(Thread.currentThread().getName(), value);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
}
