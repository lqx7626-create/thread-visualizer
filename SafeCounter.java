public class SafeCounter implements Counter{
    private int n = 0;

    @Override
    public synchronized int increment() {
        int value=++n;
        System.out.println(
            Thread.currentThread().getName()
            + " 写入：" + n
        );
        return value;
    }

    @Override
    public synchronized int get() {
        return n;
    }

    @Override
    public synchronized void printValue() {
        System.out.println(
            Thread.currentThread().getName()
            + " 读到：" + n
        );
    }
}
