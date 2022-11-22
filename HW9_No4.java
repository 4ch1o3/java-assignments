import javax.swing.JOptionPane;

public class HW9_No4 {
    public static void main(String[] args) {
        Thread th1 = new Thread(new Thread4());
        th1.start();

        String input = JOptionPane.showInputDialog("아무 값이나 입력하세요.");
        System.out.println("입력하신 값은" + input + "입니다.");
        th1.interrupt();
    }
}

// class Thread4 extends Thread {
//     public void run() {
//         int i = 10;

//         while(i != 0 && !isInterrupted()) {
//             System.out.println(i--);

//             try {
//                 Thread.sleep(1000);
//             } catch(InterruptedException e) { }
//         }

//         System.out.println("카운트가 종료되었습니다.");
//     } // main
// }

class Thread4 implements Runnable {
    public void run() {
        int i = 10;

        while(i != 0 && !Thread.currentThread().isInterrupted()) {
            System.out.println(i--);

            try {
                Thread.sleep(1000);
            } catch(InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("카운트가 종료되었습니다.");
    } // main
}