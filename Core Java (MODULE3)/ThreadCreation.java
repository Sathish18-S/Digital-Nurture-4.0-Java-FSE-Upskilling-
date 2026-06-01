public class ThreadCreation {
    static class Printer implements Runnable {
        private final String msg;
        Printer(String msg) { this.msg = msg; }
        public void run() {
            for (int i = 0; i < 5; i++) System.out.println(msg + " " + i);
        }
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(new Printer("Thread1"));
        Thread t2 = new Thread(new Printer("Thread2"));
        t1.start();
        t2.start();
    }
}
