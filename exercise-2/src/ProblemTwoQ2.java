import java.util.Scanner;

public class ProblemTwoQ2 {
    public static void main(String[] args) {
        String str = "";

        // Enter the string.
        Scanner scan = new Scanner(System.in);
        while (scan.hasNextLine()){
            str = scan.nextLine();
            // Allocate threads.
            MySecondRunnable tem = new MySecondRunnable();
            tem.setStr(str);
            new Thread(tem).start();
        }
    }
}
