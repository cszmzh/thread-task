import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class p1_2 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("i.txt");
        if (file.isFile() && file.exists()) {
            Scanner in = new Scanner(file, "utf-8");
            while (in.hasNextLine()) {
                String input = in.nextLine();
                SelfRunnable1 selfRunnable = new SelfRunnable1();
                selfRunnable.setStr(input);
                new Thread(selfRunnable).start();
            }
        }
    }
}
