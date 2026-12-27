public class DeadLock {
    private static final Object lockA = new Object();
    private static final Object lockB = new Object();

    public static void main(String[] args) {
        Thread first = new Thread(() -> {
            synchronized (lockA) {
                System.out.println("Поток 1: захватил lockA, ждёт lockB");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }
                synchronized (lockB) {
                    System.out.println("Поток 1: захватил lockB");
                }
            }
        });

        Thread second = new Thread(() -> {
            synchronized (lockB) {
                System.out.println("Поток 2: захватил lockB, ждёт lockA");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    return;
                }
                synchronized (lockA) {
                    System.out.println("Поток 2: захватил lockA");
                }
            }
        });

        first.start();
        second.start();
    }
}
