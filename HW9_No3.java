public class HW9_No3 {
    static boolean stopped = false;

    public static void main(String[] args) {
        Thread th1 = new Thread(new Thread5());
        th1.start();

        try {
            Thread.sleep(6*1000);
        } catch (Exception e) { }

        stopped = true;
        th1.interrupt(); // termination of a thread
        System.out.println("Stopped");
    }
}

class Thread5 implements Runnable {
    public void run() {
        for(int i=0; !HW9_No3.stopped; i++) {
            System.out.println(i);

            try {
                Thread.sleep(3*1000);
            } catch(Exception e) { }
        }
    } // run()
}
