import java.io.File;
import java.io.FileNotFoundException;
import java.util.Queue;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("in.txt");
        Object lock = new Object();
        if (file.isFile() && file.exists()) {
            Scanner in = new Scanner(file, "utf-8");
            while (in.hasNextLine()) {
                String input = in.nextLine();
                new Thread(new Worker(input, new WorkerCallback() {
                    @Override
                    public void onResult(boolean result) {
                        synchronized (lock) {
                            System.out.print(input);
                            System.out.print("    ");
                            System.out.print(result?"yes":"no");
                            System.out.println();
                        }


                    }
                })).start();
            }
        }



    }
}
