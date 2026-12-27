import java.util.concurrent.atomic.AtomicBoolean;

public class LiveLock {
    private static final AtomicBoolean wantsFirst = new AtomicBoolean(false);
    private static final AtomicBoolean wantsSecond = new AtomicBoolean(false);

    public static void main(String[] args) {
        Thread first = new Thread(() -> bePolite("Поток 1", wantsFirst, wantsSecond));
        Thread second = new Thread(() -> bePolite("Поток 2", wantsSecond, wantsFirst));

        first.start();
        second.start();
    }

    private static void bePolite(String name, AtomicBoolean mine, AtomicBoolean other) {
        while (true) {
            if (other.get()) {
                System.out.println(name + ": вижу, что другой хочет ресурс, уступаю");
                mine.set(false);
            } else {
                System.out.println(name + ": иду к ресурсу");
                mine.set(true);
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                return;
            }
            Thread.yield();
        }
    }
}
