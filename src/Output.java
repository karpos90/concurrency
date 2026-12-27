public class Output {
    private static final Object monitor = new Object();
    private static boolean turn = true;

    public static void main(String[] args) {
        Thread first = new Thread(() -> {
            synchronized (monitor) {
                while (true) {
                    while (!turn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            return;
                        }
                    }
                    System.out.print("1 ");
                    turn = false;
                    monitor.notify();
                }
            }
        });

        Thread second = new Thread(() -> {
            synchronized (monitor) {
                while (true) {
                    while (turn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            return;
                        }
                    }
                    System.out.print("2 ");
                    turn = true;
                    monitor.notify();
                }
            }
        });

        first.start();
        second.start();
    }
}
