import java.io.*;
import java.util.Scanner;

public class Problem2 {
    public static void main(String[] args) throws IOException {
        // read file
        Scanner scan = new Scanner(System.in);
        String s = null;
        while (scan.hasNextLine()) {//readLine
            String finalS = scan.nextLine();
            new Thread() {
                public void run() {
                    int b = 0;
                    // aab
                    Kmp kmp = new Kmp(finalS);
                    if (kmp.indexOf("aab") != -1) {
                        System.out.println(finalS + " : yes");
                    }else{
                        System.out.println(finalS + " : no");
                    }
                }
            }.start();
        }
    }
}
