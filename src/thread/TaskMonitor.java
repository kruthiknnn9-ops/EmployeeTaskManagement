package thread;

public class TaskMonitor extends Thread {

    @Override
    public void run() {
        try {
            while (true) {
                System.out.println("Monitoring pending tasks...");
                Thread.sleep(5000);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}