import java.util.concurrent.locks.ReentrantLock;

public class Main {

  /**
   * Contains locks
   * @param args
   */
  public static void main(String[] args) {
    ReentrantLock pen = new ReentrantLock();
    ReentrantLock paper = new ReentrantLock();
    /**
     * Thread alice
     */
    Thread alice = new Thread(() -> {
      while (true) {
        boolean penLocked = false;
        boolean paperLocked = false;

        try {
          penLocked = pen.tryLock();
          if (penLocked) {
            System.out.println("Alice holding pen");

            paperLocked = paper.tryLock();
            if (paperLocked) {
              System.out.println("Alice holding both pen and paper");
              break;
            }
          }
        } catch (Exception e) {
          e.printStackTrace();
        } finally {
          if (paperLocked) {
            paper.unlock();
          }
          if (penLocked) {
            pen.unlock();
          }
        }
      }
    });

    /**
     * Thread bob
     */
    Thread bob= new Thread(() -> {
      while (true) {
        boolean penLocked = false;
        boolean paperLocked = false;

        try {
          paperLocked = paper.tryLock();
          if (paperLocked) {
            System.out.println("Bob holding paper");

            penLocked = pen.tryLock();
            if (penLocked) {
              System.out.println("Bob holding both pen and paper");
              break;
            }
          }
        } catch (Exception e) {
          e.printStackTrace();
        } finally {
          if (penLocked) {
            pen.unlock();
          }
          if (paperLocked) {
            paper.unlock();
          }
        }
      }
    });

    alice.start();
    bob.start();
  }
}
