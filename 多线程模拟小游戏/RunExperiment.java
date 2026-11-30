public class RunExperiment {
    public ExperimentListener listener;
    public static int expectedValue = 60;
    public static int finalValue;

    public static void runExperiment(Counter counter,ExperimentListener listener)
        throws InterruptedException  {
        Thread[] threads = {
            new Thread(new Writer(counter,listener), "写入线程一"),
            new Thread(new Writer(counter,listener), "写入线程二"),
            new Thread(new Writer(counter,listener), "写入线程三"),
            new Thread(new Reader(counter,listener), "读取线程一"),
            new Thread(new Reader(counter,listener), "读取线程二")
        };

        for (Thread thread : threads) {
            thread.start();
        }

        // 等待所有线程结束，再输出最终结果
        for (Thread thread : threads) {
            thread.join();
        }
        
        System.out.println("最终计数：" + counter.get());
        finalValue=counter.get();
        listener.onFinish();
        System.out.println("预期计数：60");
    }
}
