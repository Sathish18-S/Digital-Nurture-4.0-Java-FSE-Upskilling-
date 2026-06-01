public class VirtualThreadsExample {
    public static void main(String[] args) throws Exception {
        for (int i = 0; i < 1000; i++) {
            Thread.ofVirtual().start(() -> System.out.println("vt"));
        }
        Thread.sleep(1000);
    }
}
