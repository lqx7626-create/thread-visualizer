public interface ExperimentListener {
    void onWrite(String threadName, int value);

    void onRead(String threadName, int value);

    void onFinish();
    
}
