import java.util.Scanner;

public class p2 {
    public static void main(String[] args) {
        String str = "";

        // Enter the string.
        Scanner scan = new Scanner(System.in);
        while (scan.hasNextLine()){
            str = scan.nextLine();
            // Allocate threads.
            SelfRunnable2 tem = new SelfRunnable2();
            tem.setStr(str);
            new Thread(tem).start();
        }
    }
}
