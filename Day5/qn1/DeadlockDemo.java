public class DeadlockDemo {

    /** 
     * @param args
     */
    public static void main(String[] args) {
        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread alice = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Alice: Holding Pen...");
                System.out.println("Alice: Waiting for Paper...");

                synchronized (lock2) {
                    System.out.println("Alice: Got Pen and Paper!");
                }
            }
        });
        Thread bob = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Bob: Holding Paper...");
                System.out.println("Bob: Waiting for Pen...");

                synchronized (lock2) {
                    System.out.println("Bob: Got Pen and Paper!");
                }
            }
        });
        alice.start();
        bob.start();
    }
} 