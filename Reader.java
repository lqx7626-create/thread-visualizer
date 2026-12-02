public class Reader implements Runnable{
    private final Counter counter;
    private final ExperimentListener listener;

    Reader(Counter counter,ExperimentListener listener) {
        this.counter = counter;
        this.listener = listener;
    }

    @Override
    public void run() {
        for (int i = 0; i < 20; i++) {
            counter.printValue();
            int value = counter.get();
            listener.onRead(Thread.currentThread().getName(), value);

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
