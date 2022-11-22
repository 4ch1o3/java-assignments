public class HW9_No2 {
    public static void main(String[] args) throws Exception
    {
        Thread th1 = new Thread(new Thread3());
        th1.start();

        try {
            Thread.sleep(5*1000);
        } catch(Exception e) { }
    
        throw new Exception("nope");
    }
}

// class Thread3 extends Thread {
//     public void run() {
//         for(int i=0; i<10; i++) {
//             System.out.println(i);

//             try {
//                 Thread.sleep(1000);
//             } catch(Exception e) { }
//         }
//     } // run ()
// }

class Thread3 implements Runnable {
    public void run() {
        for(int i=0; i<10; i++)
        {
            System.out.println(i);

            try {
                Thread.sleep(i);
            } catch(Exception e) { }
        }
    }
}