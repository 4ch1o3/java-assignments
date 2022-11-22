import java.util.*;

public class HW9_No5 {
    Vector words = new Vector<>();
    String[] data = {"apple", "banana", "computer", "diver", "event", "float", "graphics"};

    int interval = 2*1000;

    WordGenerator wg = new WordGenerator();

    public static void main(String[] args)
    {
        HW9_No5 game = new HW9_No5();

        game.wg.start();

        Vector words = game.words;

        while(true) {
            System.out.println(words);

            String prompt = ">>";
            System.out.println(prompt);

            Scanner s = new Scanner(System.in);
            String input = s.nextLine().trim();

            int index = words.indexOf(input);

            if(index != -1) {
                words.remove(index);
            }
        }
    } // main

    class WordGenerator extends Thread {
        public void run() {
            while(true) 
            {
                int rand = (int) (Math.random()*data.length);
                words.add(data[rand]);

            try {
                Thread.sleep(interval);
                } catch (Exception e) { }
            }
        } // end of run()
    } // class WordGenerator
} // HW9_No5