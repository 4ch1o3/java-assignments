// HW11_No1
import java.io.*;

public class FileHead {
    public static void main(String[] args) {
        try {
            int i = Integer.parseInt(args[0]);
            String fileName = args[1];

            File f = new File(fileName);

            if(f.exists() && !f.isDirectory()) {
                BufferedReader reader = new BufferedReader(new FileReader(fileName));

                String line = 
            }
        } catch (FileNotFoundException e) {

        }
    }
}