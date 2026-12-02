public class UnsafeCounter implements Counter {
    private int n = 0;

    @Override
    public int increment() {
        int value=++n;
        System.out.println(
            Thread.currentThread().getName()
            + " 写入：" + n
        );
        return value;
    }

    @Override
    public int get() {
        return n;
    }

    @Override
    public void printValue() {
        System.out.println(
            Thread.currentThread().getName()
            + " 读到：" + n
        );
    }
}